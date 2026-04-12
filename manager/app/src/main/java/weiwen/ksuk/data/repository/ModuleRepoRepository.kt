package weiwen.ksuk.data.repository

import weiwen.ksuk.data.model.RepoModule

interface ModuleRepoRepository {
    suspend fun fetchModules(): Result<List<RepoModule>>
}
