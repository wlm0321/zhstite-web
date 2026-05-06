function checkRetrieAdminAudit(response){
		var aac001=response.aac001;
		var aac003=response.aac003;
    	document.all.aac001.value=aac001;
    	document.all.aac003.value=aac003;
    	odin.ext.getCmp('grid1').store.removeAll();
    	odin.ext.getCmp('grid2').store.removeAll();
    	var nowDate=new Date();
		var abc=nowDate.format("Y-m-d");
		document.all.ake010_end.value=abc;
		getOrgInfo();
	}
function getInfo(){
	odin.ext.getCmp('grid1').store.removeAll();
	if((document.all.aac001.value=="")&&(document.all.aaz216.value=="")){
		alert("请选择人员或结算流水号!");
		return false;
	}
	
	var aaz107=document.all.aaz107.value;
	var aac001=document.all.aac001.value;
	var aka078=document.all.aka078.value;
	var aae030=document.all.ake010_str.value;
	var aae031=document.all.ake010_end.value;
	var aaz216=document.all.aaz216.value;
	var merDTO={};
//	merDTO.aaz107=document.all.aae044.value;
	merDTO.aaz107=document.all.aaz107.value;
	merDTO.aac001=document.all.aac001.value;
	merDTO.aka078=document.all.aka078.value;
	merDTO.ake010_str=document.all.ake010_str.value;
	merDTO.ake010_end=document.all.ake010_end.value;
	merDTO.aaz216=document.all.aaz216.value;
 	getExpInfo(merDTO,getInfoSuccess,doFail,true,true);
	}
function getInfoSuccess(response){
	var gridStore=Ext.getCmp("grid1").store;
  	var gridData=new Array(response.data.list.length);
	for(var i=0;i<response.data.list.length;i++){	
		gridData[i]=new Ext.data.Record({});
  		gridData[i].data.check=false;
		gridData[i].data.aaz216=(response.data.list[i])[0].aaz216;
		gridData[i].data.aaz217=(response.data.list[i])[0].aaz217;
		gridData[i].data.akc190=(response.data.list[i])[1].akc190;//住院门诊号
		gridData[i].data.akf003=(response.data.list[i])[2].akf003;
		gridData[i].data.aaz107=(response.data.list[i])[2].aaz107;
		gridData[i].data.aae044=(response.data.list[i])[2].aae044;
		gridData[i].data.eac001=(response.data.list[i])[3].eac001;
		gridData[i].data.aac001=(response.data.list[i])[3].aac001;
		 
		gridData[i].data.aac003=(response.data.list[i])[3].aac003;
		gridData[i].data.eae020=(response.data.list[i])[0].eae020;
		 
		gridData[i].data.aka078=(response.data.list[i])[1].aka078;
		gridData[i].data.ake010=(response.data.list[i])[0].ake010;
	    gridData[i].data.aka077=(response.data.list[i])[0].aka077;
		gridData[i].data.akc264=(response.data.list[i])[0].akc264; //费用总额
		gridData[i].data.elc007=(response.data.list[i])[0].elc007; //报销金额
		gridData[i].data.akb081=(response.data.list[i])[0].akb081; //社保支付
		gridData[i].data.ake029=(response.data.list[i])[0].ake029 + //补充大病
								(response.data.list[i])[0].eke133 +
								(response.data.list[i])[0].eke134; 
		gridData[i].data.aae283=(response.data.list[i])[0].aae283;
		gridData[i].data.aae011=(response.data.list[i])[2].aae011;
		gridData[i].data.aae036=odin.Ajax.formatDateTime((response.data.list[i])[2].aae036);
	}
	gridStore.removeAll();
	gridStore.add(gridData);
}
function doFail(){
}
function save(){
	var store = odin.ext.getCmp('grid1').store;
	  	var isCheck = false;
	  	for(i=0;i<store.getCount();i++){
	  	    var rs = store.getAt(i);
	  	    if(rs.get('check')==true){
	  	       isCheck = true;
	  	    }
	  	}
	  	if(isCheck==false){
	  	   alert("请选择数据");
	  	}else{
	  	    document.all.flag.value="1";
			odin.getGridJsonData("grid1");
			if(confirm("确认退费吗?")){
            odin.submit(document.all.merForm,doSuccess,null);
		   }
	}}
function doSuccess(){
	alert("操作成功!");
	getInfo();
  	}
function doTime(obj){
	var thisTime = obj.value.replace(/-/g,"");
	if(thisTime==""){
		obj.value="";
	}else{
		obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
	}
}

function doAae031(obj){
	doTime(obj);
	var today = new Date();
	var a = today.format('Y-m-d');
	if(obj.value>a){
		alert("不能大于今天!");
		obj.value=a;
	}
}

function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}
function getOrgInfo(){
	odin.ext.getCmp('grid2').store.removeAll();
	if(document.all.aac001.value==""){
		alert("请选择人员!");
		return false;
	}
	var aac001=document.all.aac001.value;
	getMedOrgInfo(aac001,getMedOrgInfoSuccess,doFail,false,false);
}
function getMedOrgInfoSuccess(response){
	var gridStore=Ext.getCmp("grid2").store;
  	var gridData=new Array(response.data.kci2List.length);
	for(var i=0;i<response.data.kci2List.length;i++){		
		gridData[i]=new Ext.data.Record({});
  		gridData[i].data.check=false;
		gridData[i].data.aaz217=(response.data.kci2List[i])[0];//人员医疗就诊id
		gridData[i].data.ekz017=(response.data.kci2List[i])[1];//住院标志
		gridData[i].data.akc190=(response.data.kci2List[i])[2];//住院号
		gridData[i].data.akf003=(response.data.kci2List[i])[3];//开通ip
		gridData[i].data.aac001=(response.data.kci2List[i])[4];
		gridData[i].data.aae044=(response.data.kci2List[i])[5];
		gridData[i].data.eae020=(response.data.kci2List[i])[6];
		gridData[i].data.aka078=(response.data.kci2List[i])[7];
	 
		
		gridData[i].data.aae030=(response.data.kci2List[i])[8];
		gridData[i].data.aae031=(response.data.kci2List[i])[9];
		gridData[i].data.aaz107=(response.data.kci2List[i])[10];
	}
	gridStore.removeAll();
	gridStore.add(gridData);
}
function applyCan(){
	var store = odin.ext.getCmp('grid2').store;
	  	var isCheck = false;
	  	for(j=0;j<store.getCount();j++){
	  	    var rs = store.getAt(j);
	  	    if(rs.get('check')==true){
	  	       isCheck = true;
	  	    }
	  	}
	  	if(isCheck==false){
	  	   alert("请选择数据");
	  	}else{
	  	    document.all.flag.value="2";
			odin.getGridJsonData("grid2");
			if(confirm("确认取消登记吗?")){
				odin.submit(document.all.merForm,doSuccess2,null);
			};
            
			}
}
function doSuccess2(){
	alert("操作成功!");
	getOrgInfo();
  	}
  	
  	
  	
  	function openHospitalInfoCommonQuery(){
  	 
		var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do?",null,"help:no;status:yes;dialogWidth:50;dialogHeight:33");	
		if(rs){
			//document.all.aae044.value=rs.aae044;   
			document.all.aaz107.value=rs.aaz107;
		 
			odin.setSelectValue("sakb020",rs.aae044);
		}	
	}
	function getInfo1(record,index){
		 
		 
			 
			document.all.aaz107.value=record.get('key');
	 
			odin.setSelectValue("sakb020",record.get('value'));
		
		
		
	 
		
	 
	}

