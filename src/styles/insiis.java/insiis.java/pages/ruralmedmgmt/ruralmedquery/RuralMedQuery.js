function query(){
	var aac003 = document.all.aac003.value;
	var aae135 = document.all.aae135.value;
	queryBasicInfo(aac003, aae135, queryBasicSucc, null);
}

function queryBasicSucc(response){
	var basicinfoStore = Ext.getCmp("basicinfo").store;
	var basicinfoData = new Array(response.data.length);
	for(var i=0; i<response.data.length; i++){
		basicinfoData[i] = new Ext.data.Record({});
		basicinfoData[i].data.aac001 = response.data[i].aac001;	//人员ID
		basicinfoData[i].data.aac003 = response.data[i].aac003;	//姓名
		basicinfoData[i].data.aae135 = response.data[i].aae135;	//身份证
		basicinfoData[i].data.aac004 = response.data[i].aac004;	//性别
		basicinfoData[i].data.aac005 = response.data[i].aac005;	//民族
		basicinfoData[i].data.aac006 = response.data[i].aac006;	//出生日期
		basicinfoData[i].data.aac017 = response.data[i].aac017;	//婚姻状况
	}
	basicinfoStore.removeAll();
	basicinfoStore.add(basicinfoData);
}

function getRuralMedInfo(){
	var grid = Ext.getCmp('basicinfo');
	var record = grid.getSelectionModel().getSelections()[0];
	var aac001 = record.data.aac001;
	var aae135 = record.data.aae135;
	getPoliceData(aae135,getPolDataSucc,null);
	getRuralMedInsInfo(aac001,getInsInfoSucc,null);
}

function getPolDataSucc(response){
	var policedataStore = Ext.getCmp("policedata").store;
	var policedataData = new Array(1);
	for(var i=0; i<1; i++){
		policedataData[i] = new Ext.data.Record({});
		policedataData[i].data.aae001 = response.data[i].aae001;	//年度
		policedataData[i].data.aac003 = response.data[i].aac003;	//姓名
		policedataData[i].data.eaz088 = response.data[i].eaz088;	//户号
		policedataData[i].data.eaz079 = response.data[i].eaz079;	//户别
		policedataData[i].data.aaa156 = response.data[i].aaa156;	//与户主关系
		policedataData[i].data.eaz077 = response.data[i].eaz077;	//街路巷
		policedataData[i].data.eaz076 = response.data[i].eaz076;	//村居委会
		policedataData[i].data.eab009 = response.data[i].eab009;	//镇街
	}
	policedataStore.removeAll();
	policedataStore.add(policedataData);
}

function getInsInfoSucc(response){
	var insinfoStore = Ext.getCmp("ruralmedinsinfo").store;
	var insinfoStoreData = new Array(1);
	for(var i=0; i<1; i++){
		insinfoStoreData[i] = new Ext.data.Record({});
		insinfoStoreData[i].data.aae001 = response.data[i].aae001;	//年度
		insinfoStoreData[i].data.aae140 = response.data[i].aae140;	//险种
		insinfoStoreData[i].data.eac094 = response.data[i].eac094;	//征地
		insinfoStoreData[i].data.eac048 = response.data[i].eac048;	//低保
		insinfoStoreData[i].data.eac095 = response.data[i].eac095;	//独生子女
		insinfoStoreData[i].data.eac096 = response.data[i].eac096;	//复员军人
		insinfoStoreData[i].data.eac097 = response.data[i].eac097;	//教师
		insinfoStoreData[i].data.eac098 = response.data[i].eac098;	//劳模
		insinfoStoreData[i].data.aaz289 = response.data[i].aaz289;	//缴费
	}
	insinfoStore.removeAll();
	insinfoStore.add(insinfoStoreData);
}

function clear(){
	odin.reset();
}

function compute(){}

function save(){}

