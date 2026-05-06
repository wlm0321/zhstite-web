var canSave = false;
function doSelect(record){
	//人员ID
	document.all.aac001.value = record.aac001;
	var aac001 = document.all.aac001.value;
	if(aac001 == null || aac001 == ""){
		alert("请输入人员信息");
	}
//	PaymentOver15Years(aac001,PaymentOver15YearsSuccess,null);
	checkPersonStatus(aac001, checkPersonStatusSucc, null );
	checkPersonCollect(aac001,checkPersonCollectSucc, null);
	getInsureInfo(aac001, getInsureInfoSucc, null);

}
//function PaymentOver15YearsSuccess(record){
//	if(record.data=="1"){
//		if(confirm("2014年7月1日后参保的人员，缴费必须满１５年，是否继续操作或取消操作")){
//			
//		}else{
//			odin.reset();
//		}
//	}
//	
//}

///新增农保算入或者不算入
function nbsrbj(){
	var aac001 = document.all.aac001.value;
	var aaz159 = document.all.aaz159.value;
	queryCollectInfo(aac001, aaz159, queryCollectInfoSucc, null);
}
function nbbsrbj(){
	var aac001 = document.all.aac001.value;
	var aaz159 = document.all.aaz159.value;
	queryCollectInfo2(aac001, aaz159, queryCollectInfoSucc, null);
}
function doReset(){
	odin.reset();
}

function checkPersonStatusSucc(response){
	
}

function checkPersonCollectSucc(response){
	if(response.data!="1"){
		alert("该人员当年居保还未缴费，请确定是否需要补缴！");
	}
}

function getInsureInfoSucc(response){
	document.all.aaz159.value = response.data;
	var aac001 = document.all.aac001.value;
	var aaz159 = document.all.aaz159.value;
	queryCollectInfo(aac001, aaz159, queryCollectInfoSucc, null);
}

function save(){
	if(canSave != true){
		alert("没有计算不允许保存");
		return false;
	}
	odin.getGridJsonData("grid1");
	odin.getGridJsonData("grid2");
	odin.submit(document.jubaodeferredcontrApplyForm, saveSucc, null);
}

function saveSucc(response){
	alert("保存成功");
	odin.billPrint("JX01019034","","sno "+response.data+" aac001 "+document.all.aac001.value,true);
	odin.reset();
}

function clear(){
	odin.reset();
}

function compute(){
	var grid1 = odin.getGridJsonData("grid1");
	var aac001 = document.all.aac001.value;
	var aaz159 = document.all.aaz159.value;
	calc(aac001,aaz159,grid1,calcSucc,null);
}

function calcSucc(response){
		var grid1Store=Ext.getCmp("grid1").store;
    var rs=new Array(response.data.length);
  	for(i=0;i<response.data.length;i++){
    	rs[i] = new Ext.data.Record(response.data[i]);
    	rs[i].data.check = true;
    }
	grid1Store.removeAll();
  	grid1Store.add(rs);
  	canSave = true;
}

function query(){
	var aac001 = document.all.aac001.value;
	var aaz159 = document.all.aaz159.value;
	queryCollectInfo(aac001, aaz159, queryCollectInfoSucc, null);
}

function queryCollectInfoSucc(response){
	var grid1Store=Ext.getCmp("grid1").store;
    var rs=new Array(response.data.grid1.length);
  	for(i=0;i<response.data.grid1.length;i++){
    	rs[i] = new Ext.data.Record(response.data.grid1[i]);
    	rs[i].data.check = true;
    }
	grid1Store.removeAll();
  	grid1Store.add(rs);
  	
  	var grid2Store=Ext.getCmp("grid2").store;
    var rs=new Array(response.data.grid2.length);
  	for(i=0;i<response.data.grid2.length;i++){
    	rs[i] = new Ext.data.Record(response.data.grid2[i]);
    	rs[i].data.aae079 = odin.Ajax.formatDate(response.data.grid2[i].aae079);
    }
	grid2Store.removeAll();
  	grid2Store.add(rs);
  	canSave = false;
}

