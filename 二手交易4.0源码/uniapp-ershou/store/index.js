import Vue from 'vue'
import Vuex from 'vuex'
import tabbarModule from './modules/tabbar'
import equipmentModule from './modules/equipment'
import homeModule from './modules/home'

Vue.use(Vuex)

export default new Vuex.Store({
	state: {},
	modules: {
		tabbarModule,
		equipmentModule,
		homeModule
	},
	getters: {
		tabbarList: state => state.tabbarModule.list,
		current: state => state.tabbarModule.current,
		tabbarHeight: state => state.tabbarModule.height,
		eq_statusBarHeight: state => state.equipmentModule.statusBarHeight,
		// publishPanel: state => state.homeModule.publishPanel,
		allow_ani: state => state.homeModule.allow_ani
	}
})