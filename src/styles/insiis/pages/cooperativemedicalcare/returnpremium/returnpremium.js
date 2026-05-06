function query(){
	
}
function doQuery(){
	
}

function clear(){
	odin.reset();
}


function compute(){
	
}

function setchange(){
	var eaz040 = document.all.eaz040.value;
	if(eaz040 == '2'){
		Ext.getCmp('mygroupBox1').expand();		
	}
	if(eaz040 != '2'){
		Ext.getCmp('mygroupBox1').collapse();		
	}
}

var aae135;
var aac001;
function checkPersonInfo(record){
	aac001 = record.aac001;
	document.all.aac001.value = aac001;
	aae135=record.aae135;
	getBankAcc(aae135,getAccSucc,null);	
	getDY(aac001,getDYSucc,null);
}
function getDYSucc(response){
	if(response.data)
	document.all.aae030.value=response.data;
}
function getAccSucc(response)
{
	if(response.data.aae010==''||response.data.aae010==null)
	{
		
		alert('该人员未办理绑定市民卡业务，请先办理！');
	}
	else 
	{
		
		document.all.aae009.value=response.data.aae009;
		document.all.aae010.value=response.data.aae010;
		document.all.aae136.value=aae135;
		odin.setSelectValue('aae008',response.data.aae008);
		
	}
	getAcn2AndAc43ByAcc001(aac001,getAcn2AndAc43ByAcc001Success,getAcn2AndAc43ByAcc001Fail);
}
function getAcn2AndAc43ByAcc001Success(response){
	
		var addStore = Ext.getCmp('list').store;
		addStore.removeAll();
		var addData=new Array(response.data.length);
		for(var i=0;i<response.data.length;i++){
			addData[i]=new Ext.data.Record({});
			addData[i] = new Ext.data.Record({});
			addData[i].data.check = false;
			addData[i].data.aac001 = response.data[i].aac001;
			addData[i].data.aac003 = response.data[i].aac003;
			document.all.aac003.value = response.data[i].aac003;
			addData[i].data.aac004 = response.data[i].aac004;
			addData[i].data.aae135 = response.data[i].aae135;
			document.all.aae135.value = response.data[i].aae135;
			addData[i].data.eac130 = response.data[i].eac130;
			addData[i].data.eac131 = response.data[i].eac131;
			addData[i].data.eac132 = response.data[i].eac132;
			addData[i].data.aae022 = response.data[i].aae022;
			addData[i].data.aae024 = response.data[i].aae024;
			addData[i].data.aaz223 = response.data[i].aaz223;
			addData[i].data.aae003 = response.data[i].aae003;
		}		
		addStore.removeAll();
		addStore.add(addData);	
		
}

 function getAcn2AndAc43ByAcc001Fail(response){
        odin.showErrorMessage(response);
 }

function save(){
	
	//如果退还原因是死亡的  死亡时间为必填
	var eaz040 = document.all.eaz040.value;
	if(eaz040 != null && eaz040 != "" && eaz040 == "2"){
		var deathtime = document.all.deathtime.value;
		if(deathtime == null || deathtime == ""){
			alert("当退还原因为死亡时，死亡时间为必填");
			return false;
		}
	}
	
	
	odin.getGridJsonData("list");
	var aa=false
	odin.ext.getCmp('list').stopEditing(); 
	var listStore=Ext.getCmp("list").store;
	if(listStore.data.length==0){
		alert("没有退费人员，请不要点击保存");
		return false;
	}
	for(i=0;i<listStore.data.length; i++){
		if(listStore.data.itemAt(i).get("check")!=null && listStore.data.itemAt(i).get("check")!=false && listStore.data.itemAt(i).get("check")!="0"){
			aa=true;
			break;
		}
	}
	if(aa==false){
		alert("没有退费人员，请不要点击保存");
		return false;
	}
	var aac001 = document.all.aac001.value;
	var deathtime=document.all.deathtime.value;
	deathtime=deathtime.replace(/\s|\-/g, "");
	if(document.all.aae030.value){
		var aae030=document.all.aae030.value.substring(0,4);
		var flag=true;	
		for(i=0;i<listStore.data.length; i++){
			if(listStore.data.itemAt(i).get("check")){
				var aae003=(listStore.data.itemAt(i).get("aae003")+"").substring(0,4);
				if(aae003!=aae030){
					flag=false;
				}
			}
		}
		if(flag){
			odin.submit(document.ReturnPremiumFrom,saveSuccess,saveFail);
		}else{
		alert(aac001);
			if(deathtime.substring(0,4)>'2020'&&aac001!='3013465621'){	
			alert("2021年1月1日后死亡的不能退费");
			odin.reset();
		}else{ 
			odin.submit(document.ReturnPremiumFrom,saveSuccess,saveFail);
		}
		}
	}else{
		if(deathtime.substring(0,4)>'2020'&&aac001!='3013465621'){	
			alert("2021年1月1日后死亡的不能退费");
			odin.reset();
		}else{
			odin.submit(document.ReturnPremiumFrom,saveSuccess,saveFail);
		}
	}
}

var aaz002;
function saveSuccess(response){
	aaz002=response.data;
	odin.confirm("保存成功，是否打印嘉兴市城乡居民医疗保险退费审批表",doOther,"提示");
}
function saveFail(response){
	odin.showErrorMessage(response);
}

function doOther(btn)
    {
    	 if(btn=="ok"){
    	 	odin.billPrint("JX11071914","","aaz002 "+aaz002,true);
    	 }
         odin.reset();
    }

///根据征收方式获取缴费方式
	function getEaa035()
	{
		var aab033 = document.all.aab033.value;
		var eaa035 = null;
		if(aab033=='2'||aab033=='6'||aab033=='7'){
			odin.setSelectValue('eaa035','1');
			odin.setSelectValue('eaz133',"1");
		}else{
			odin.setSelectValue('eaa035','2');
			odin.setSelectValue('eaz133',"2");
		}
	}

