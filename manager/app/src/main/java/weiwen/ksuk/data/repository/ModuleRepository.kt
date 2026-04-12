package weiwen.ksuk.data.repository

import weiwen.ksuk.data.model.Module
import weiwen.ksuk.data.model.ModuleUpdateInfo

interface ModuleRepository {
    suspend fun getModules(): Result<List<Module>>
    suspend fun checkUpdate(module: Module): Result<ModuleUpdateInfo>
}
