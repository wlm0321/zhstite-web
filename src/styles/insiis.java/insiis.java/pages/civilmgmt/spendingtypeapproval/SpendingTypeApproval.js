
function doSelect(record){
	var aac001=record.aac001;
	if(aac001==null || aac001==''){
		alert("请先选择人员！");
		return;
	}
	checkPerson(aac001,checkPersonSucc,checkPersonFail);
}

function query(){
	checkPerson("",checkPersonSucc,checkPersonFail);//查询全部未审核处理信息
}

function checkPersonSucc(response){
	var list=response.data;
	var grid=Ext.getCmp('grid2').store;
	var data=new Array(response.data.length);
	for(var i=0;i<response.data.length;i++){
		data[i]=new Ext.data.Record({});
		data[i].data.aaz002=response.data[i].aaz002;
		data[i].data.aaz308=response.data[i].aaz308;
		data[i].data.aac001=response.data[i].aac001;
		data[i].data.hkc001=response.data[i].hkc001;
		data[i].data.aac003=response.data[i].aac003;
		//alert(response.data[i].aac003);
		data[i].data.aae135=response.data[i].aae135;
		data[i].data.aaa121=response.data[i].hkc051;
		data[i].data.hkc037=response.data[i].hkc037;
		data[i].data.hkc052=response.data[i].hkc052;
		data[i].data.hkc078=response.data[i].hkc078;
		data[i].data.hkc079=response.data[i].hkc079;
		data[i].data.hkc303=response.data[i].hkc303;
		data[i].data.aaa='<a href=javascript:audit('+response.data[i].aac001+','+response.data[i].aaz002+','+response.data[i].aaz308+');>审批</a>';
		//alert(response.data[i].aac001);
	}
	grid.removeAll();
	grid.add(data);
}

function audit(aac001,aaz002,aaz308){
	var rs=window.showModalDialog(contextPath+"/pages/civilmgmt/spendingtypeapproval/DistrictInfo.jsp?aac001="+aac001+"&aaz002="+aaz002+"&aaz308="+aaz308,MDParam,"help:no;status:no;dialogWidth:50;dialogHeight:33");
	
		//alert(rs);
	if(rs=="ok"){
		odin.reset();
		return;
	}
}

function checkPersonFail(response){
	
}



function save(){
	
    //alert(document.all.hkc2Data.value.toString());
 	odin.submit(DistrictTerAuditForm,saveSucc,saveFail);
}

function saveSucc(response){
	var flag=document.all.flag.value;
	alert("保存成功！");
}

function saveFail(response){
	
}

function doReset(){
}

function getEab009(){
	//odin.setSelectValue("eab009",null);
	//clearEab009();
	//odin.setSelectValue("eab030",null);
 	//clearEab030();
    var aab301=document.all.aab301.value;
   	odin.loadDataForSelectStore('eab009','EAB009',aab301,null,true);
   }

function getEab030(){
	//odin.setSelectValue("eab030","");
	//clearEab030();
	var eab009=document.all.eab009.value;
	odin.loadDataForSelectStore('eab030','EAB030',eab009,null,true);
}

/////////清空镇/街道选项///////////
   function clearEab009()
   {
   	var store = odin.ext.getCmp("eab009_combo").store;
   	var count = store.getCount();
		for(i=0;i<count;i++){ 
			store.remove(store.getAt(0));
		}
   }
   /////////清空村/社区选项///////////
   function clearEab030()
   {
   	var store = odin.ext.getCmp("eab030_combo").store;
   	var count = store.getCount();
		for(i=0;i<count;i++){ 
			store.remove(store.getAt(0));
		}
   }
   
   
  function openEmpInfoCommonQuery(){
  	var aac001=document.all.aac001.value;
  	if(aac001==null||aac001==""){
  		alert("请先选择申请人！");
  		return;
  	}
  	var obj={};
  	obj.flag="add";
  	obj.aac001=aac001;
  	
	var rs=window.showModalDialog(contextPath+"/pages/civilmgmt/inforeg/FamilyMemberInfoReg.jsp",obj,"help:no;status:no;dialogWidth:50;dialogHeight:23");
	if(rs){
		var grid=Ext.getCmp('gridItem').store;
	    var data=grid.data;
	    var count = data.length;
	    for(var i=0;i<count;i++){
	    	if(data.itemAt(i).get("aac001")==rs.aac001){
	    		alert("该人员已经在存在！");
	    		return;
	    	}
		}    
		var aac006_1=rs.aac006;
		odin.addGridRowData('gridItem',{aaa:'<a href=javascript:doDelete('+rs.aac001+');>删除</a>',aac001:rs.aac001,hkc023:rs.hkc023,aae144:rs.hkc072,aac003:rs.aac003,
		         aae135:rs.aae135,age:rs.age,aac006:aac006_1,aac004:rs.aac004,hkc073:rs.hkc073,hkc026:rs.hkc026,
		         hkc025:rs.hkc025,hkc027:rs.hkc027,hkc028:rs.hkc028,hkc029:rs.hkc029,aac011:rs.aac011,hkc030:rs.hkc030,
		         hkc031:rs.hkc031,aae044:rs.aae044,hkc032:rs.hkc032 ,hkc033:rs.hkc033,eac149:rs.eac149,hkc034:rs.hkc034});
		document.all.hkc014.value=count+1;
		changeHkc018();
	}
	
}

function doModify(){
	alert("修改");
}
	
//删除家庭成员信息
function doDelete(aac001){
	if(confirm("确定删除该人员信息！")){
		doDelete1(aac001);
	}
	return;
}

/**
 * 根据传入的人员内码删除其信息
 */
function doDelete1(aac001){
	var grid=Ext.getCmp('gridItem').store;
    var data=grid.data;
    var count = data.length;
    for(var i=0;i<count;i++){
    	if(data.itemAt(i).get("aac001")==aac001){
    		grid.remove(data.itemAt(i));
    	}
	}
	document.all.hkc014.value=count-1;  
	changeHkc018();  
	//alert("删除");
}


function changeHkc018(){
	var hkc018=document.all.hkc018.value;
	if(hkc018=="" || hkc018==0){
		return;
	}
	var hkc014=document.all.hkc014.value;
	if(hkc014==""||hkc014==0){
		return;
	}
	document.all.hkc019.value=(hkc018/hkc014);
}

