import App from './App'
// import store from './store'
// #ifndef VUE3
import Vue from 'vue'
import './uni.promisify.adaptor'
// import routeController from './mixins/routeController'
import queue from './common/queue'
import HttpRequest from '@/common/httpRequest'
import empty from './components/empty'
import uView from '@/uni_modules/uview-ui'
Vue.use(uView);
// Vue.mixin(routeController)
import {
	navigateTo,
	redirectTo,
	switchTab,
	reLaunch
} from './utils/jump';
Vue.prototype.navigate = navigateTo;
Vue.prototype.redirectTo = redirectTo;
Vue.prototype.switchTab = switchTab;
Vue.prototype.reLaunch = reLaunch;
Vue.prototype.$Request = HttpRequest;
Vue.prototype.$queue = queue;
Vue.component('empty', empty);
Vue.config.productionTip = false
App.mpType = 'app'
const app = new Vue({
	...App
})
// require('./utils/request_config')(app)
app.$mount()
// #endif

// #ifdef VUE3
import {
	createSSRApp
} from 'vue'
export function createApp() {
	const app = createSSRApp(App)
	return {
		app
	}
}
// #endif