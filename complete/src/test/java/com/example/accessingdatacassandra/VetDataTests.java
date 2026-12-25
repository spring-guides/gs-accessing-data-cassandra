package com.example.accessingdatacassandra;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class VetDataTests {

	@Test
	void savesJanesSpecialtiesAsSeparateSetElements() throws Exception {
		VetRepository repository = mock(VetRepository.class);
		when(repository.save(any(Vet.class))).thenAnswer(call -> call.getArgument(0));

		new AccessingDataCassandraApplication().clr(repository).run();

		ArgumentCaptor<Vet> vets = ArgumentCaptor.forClass(Vet.class);
		verify(repository, times(2)).save(vets.capture());
		assertThat(vets.getAllValues()).filteredOn("firstName", "Jane").singleElement()
				.satisfies(jane -> assertThat(jane.getSpecialties()).containsExactlyInAnyOrder("radiology", "surgery"));
	}

}
