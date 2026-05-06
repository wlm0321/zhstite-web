function clear(){
	var showResult = function(btn){    
		if(btn=="ok"){	
			odin.formClear(document.all.egrForm);
			document.getElementById("aae013").value = "";
		}        
	}
	odin.confirm("确定清空！",showResult,"提示!");	
}

function checkRetrieAdminAudit(response){
	odin.formClear(document.all.egrHosForm);	
	var aac001=response.aac001;
    var aac003=response.aac003;	
    document.all.aac001.value=aac001;
    document.all.aac003.value=aac003;
    document.all.eac001.value=response.eac001;
    var nowDate=new Date();
	var abc=nowDate.format("Y-m-d");
    document.all.aae030.value=abc;
    odin.setSelectValue('aka083','32');
    checkMsg(aac001,MDParam.param1,isTheBodySuccess,null);
    
    //获取医保联系手机
	getEac101yb(aac001,getEac101ybSuccess,null);
	//获取医保其他联系电话
	getAae014yb(aac001,getaae014ybSuccess,null);
	//获取绑定手机
	getTelToAcc001(aac001,getTelToAcc001Success,null);
	//获取养老待遇联系电话
	getAae005dy(aac001,getAae005dySuccess,null);
} 

function checkRetrieAdminAudits(response){
	odin.formClear(document.all.EgressHospitalizeSHForm);	
	if(response.aac001!=null){
		var aac001=response.aac001;
    	var aac003=response.aac003;	
	    document.all.aac001.value=aac001;
	    document.all.aac003.value=aac003;
   		document.all.eac001.value=response.eac001;
	}else{
		var aac001 = -1;
	}
    var nowDate=new Date();
	var abc=nowDate.format("Y-m-d");
    document.all.aae030.value=abc;
    odin.setSelectValue('aka083','32');
    checkMsgs(aac001,MDParam.param1,checkMsgsSuccess,null);
    
    //获取医保联系手机
	getEac101yb(aac001,getEac101ybSuccess,null);
	//获取医保其他联系电话
	getAae014yb(aac001,getaae014ybSuccess,null);
	//获取绑定手机
	getTelToAcc001(aac001,getTelToAcc001Success,null);
	//获取养老待遇联系电话
	getAae005dy(aac001,getAae005dySuccess,null);
} 

function getEac101ybSuccess(response){
	if(response.data !=null && response.data != "" ){
		document.all.eac101.value = response.data;
	}
}
function getaae014ybSuccess(response){
	if(response.data !=null && response.data != "" ){
		document.all.aae0142.value = response.data;
	}
}
function getTelToAcc001Success(response){
	if(response.data !=null && response.data != "" ){
		document.all.tel.value = response.data;
	}
}
function getAae005dySuccess(response){
	if(response.data !=null && response.data != "" ){
		document.all.aae005dy.value = response.data;
	}
}

function isTheBodySuccess(response){
	if((response.data.flag == "-1")){
      	if(!confirm("该人员当前时间不享受医疗待遇！"+"\n"+"执行修改点 “确定”")){
      	    odin.reset();
	  	}   	  	
	}
	var gridStore=Ext.getCmp("grid1").store;
	var gridData=new Array(response.data.kc20List.length); 
	for(var i=0;i<response.data.kc20List.length;i++){		
		gridData[i]=new Ext.data.Record({});
		if((response.data.kc20List[i])[0]==null){
  			gridData[i].data.aka084=0;
  		}else{
  			gridData[i].data.aka084=(response.data.kc20List[i])[0] ;
  		}
  	    gridData[i].data.aaz267=(response.data.kc20List[i])[1];
		gridData[i].data.aka084=(response.data.kc20List[i])[2];
		gridData[i].data.aaz308=(response.data.kc20List[i])[3];	 
		var aae030=(response.data.kc20List[i])[4];
		var aae031=(response.data.kc20List[i])[5];
		var a= aae030.toString().substr(0,4)+"-"+aae030.toString().substr(4,2)+"-"+aae030.toString().substr(6,2);
        var b= aae031.toString().substr(0,4)+"-"+aae031.toString().substr(4,2)+"-"+aae031.toString().substr(6,2); 

		var aae031=(response.data.kc20List[i])[5];
		var a= aae030.toString().substr(0,4)+"-"+aae030.toString().substr(4,2)+"-"+aae030.toString().substr(6,2);       
        var b= aae031.toString().substr(0,4)+"-"+aae031.toString().substr(4,2)+"-"+aae031.toString().substr(6,2); 		 
		gridData[i].data.aae030=a;		 
		gridData[i].data.aae031= b;
		if((response.data.kc20List[i])[6]!=null){
			gridData[i].data.aae044=(response.data.kc20List[i])[6];
		}
		gridData[i].data.aaz286=(response.data.kc20List[i])[7] ;
		gridData[i].data.akb041=(response.data.kc20List[i])[8] ;
		gridData[i].data.aaz294=(response.data.kc20List[i])[9] ;
		gridData[i].data.ake017=(response.data.kc20List[i])[10] ;
		gridData[i].data.akc172=(response.data.kc20List[i])[11] ;		
		gridData[i].data.aka120=(response.data.kc20List[i])[12] ;		
		gridData[i].data.aka121=(response.data.kc20List[i])[13] ;		
		gridData[i].data.akf001=(response.data.kc20List[i])[14] ;
		gridData[i].data.aae190=(response.data.kc20List[i])[15] ;
		gridData[i].data.eke072=(response.data.kc20List[i])[16] ;
		gridData[i].data.aae016=(response.data.kc20List[i])[17] ;
     	gridData[i].data.aka083=(response.data.kc20List[i])[18] ;
		gridData[i].data.eka010=(response.data.kc20List[i])[19] ;		
		gridData[i].data.aae011=(response.data.kc20List[i])[20] ; 
    	gridData[i].data.akb022_1 = (response.data.kc20List[i])[22] ;
    	gridData[i].data.akb022_2 = (response.data.kc20List[i])[23] ;    	
    	gridData[i].data.aae013 = (response.data.kc20List[i])[24];
    	gridData[i].data.operatorname = (response.data.kc20List[i])[25];	    	
    	gridData[i].data.aae036 = (response.data.kc20List[i])[26];
	}
	gridStore.removeAll();
	gridStore.add(gridData);
}

function checkMsgsSuccess(response){
//	if((response.data.flag == "-1")){
//      	if(!confirm("该人员当前时间不享受医疗待遇！"+"\n"+"执行修改点 “确定”")){
//      	    odin.reset();
//	  	}   	  	
//	}
	var gridStore=Ext.getCmp("grid1").store;
	var gridData=new Array(response.data.kc20List.length); 
	for(var i=0;i<response.data.kc20List.length;i++){		
		gridData[i]=new Ext.data.Record({});
		if((response.data.kc20List[i])[0]==null){
  			gridData[i].data.aka084=0;
  		}else{
  			gridData[i].data.aka084=(response.data.kc20List[i])[0] ;
  		}
  	    gridData[i].data.aaz267=(response.data.kc20List[i])[1];
		gridData[i].data.aka084=(response.data.kc20List[i])[2];
		gridData[i].data.aaz308=(response.data.kc20List[i])[3];	 
		var aae030=(response.data.kc20List[i])[4];
		var aae031=(response.data.kc20List[i])[5];
		var a= aae030.toString().substr(0,4)+"-"+aae030.toString().substr(4,2)+"-"+aae030.toString().substr(6,2);
        var b= aae031.toString().substr(0,4)+"-"+aae031.toString().substr(4,2)+"-"+aae031.toString().substr(6,2); 

		var aae031=(response.data.kc20List[i])[5];
		var a= aae030.toString().substr(0,4)+"-"+aae030.toString().substr(4,2)+"-"+aae030.toString().substr(6,2);       
        var b= aae031.toString().substr(0,4)+"-"+aae031.toString().substr(4,2)+"-"+aae031.toString().substr(6,2); 		 
		gridData[i].data.aae030=a;		 
		gridData[i].data.aae031= b;
		if((response.data.kc20List[i])[6]!=null){
			gridData[i].data.aae044=(response.data.kc20List[i])[6];
		}
		gridData[i].data.aaz286=(response.data.kc20List[i])[7] ;
		gridData[i].data.akb041=(response.data.kc20List[i])[8] ;
		gridData[i].data.aaz294=(response.data.kc20List[i])[9] ;
		gridData[i].data.ake017=(response.data.kc20List[i])[10] ;
		gridData[i].data.akc172=(response.data.kc20List[i])[11] ;		
		gridData[i].data.aka120=(response.data.kc20List[i])[12] ;		
		gridData[i].data.aka121=(response.data.kc20List[i])[13] ;		
		gridData[i].data.akf001=(response.data.kc20List[i])[14] ;
		gridData[i].data.aae190=(response.data.kc20List[i])[15] ;
		gridData[i].data.eke072=(response.data.kc20List[i])[16] ;
		gridData[i].data.aae016=(response.data.kc20List[i])[17] ;
     	gridData[i].data.aka083=(response.data.kc20List[i])[18] ;
		gridData[i].data.eka010=(response.data.kc20List[i])[19] ;		
		gridData[i].data.aae011=(response.data.kc20List[i])[20] ; 
    	gridData[i].data.akb022_1 = (response.data.kc20List[i])[22] ;
    	gridData[i].data.akb022_2 = (response.data.kc20List[i])[23] ;    	
    	gridData[i].data.aae013 = (response.data.kc20List[i])[24];
    	gridData[i].data.operatorname = (response.data.kc20List[i])[25];	    	
    	gridData[i].data.aae036 = (response.data.kc20List[i])[26];
    	if((response.data.kc20List[i])[17]=='1'){
    		gridData[i].data.ywlx = "新增";
    	}else if((response.data.kc20List[i])[17]=='4'){
    		gridData[i].data.ywlx = "修改";
    	}else if((response.data.kc20List[i])[17]=='5'){
    		gridData[i].data.ywlx = "删除";
    	}
	}
	gridStore.removeAll();
	gridStore.add(gridData);
}

function openQuery(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do",null,"help:no;status:yes;dialogWidth:55;dialogHeight:38");	
	if(rs){
		document.all.aaz286.value=rs.aaz107;
		odin.setSelectValue('aae044',rs.aae044);
		document.all.akb0201.value=rs.akb020;	
		odin.setSelectValue('akb022_1',rs.akb022);
	}	
}



function success(response){
	alert("操作成功!"); 
	var aac001=document.all.aac001.value;
	var aae013=document.all.aae013.value;
	var aaz267=response.data;
	checkMsg(aac001,MDParam.param1,isTheBodySuccess,null);
	odin.formClear(egrHosForm);
	document.all.aac001.value=aac001;
}

function getInfo(record,index){
	document.all.aaz286.value=record.get('key'); 
	odin.setSelectValue("aae044",record.get('value'));
}

function getInfo1(record,index){
	 document.all.aaz294.value=record.get('key');
	 document.all.akb020.value=record.get('key');	 
     document.all.akc172.value=record.get('value');
}

function queryHospt(){
	document.all.aaz294.value=record.get('key');//转往定点医疗机构ID
	document.all.akb020.value=record.get('key');
 	document.all.akc172.value=record.get('value');;//转往定点医疗机构名字
}

function queryHospt(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do",null,"help:no;status:yes;dialogWidth:55;dialogHeight:38");	
	if(rs){
		document.all.aaz294.value=rs.aaz107;
		odin.setSelectValue('akc1721',rs.aae044);
		document.all.akb020.value=rs.akb020;
		document.all.akc172.value=document.all.akc1721.value;
		odin.setSelectValue('akb022_2',rs.akb022);
	}
}

function getInfo2(record,index){
    document.all.aka120.value=record.get('key'); 
	document.all.aka121.value=record.get('value'); 
	odin.setSelectValue("aka1201",record.get('key'));
	document.all.aae190.value=document.all.aka121.value;
}

function openDiseaseInfoCommonQuery(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openDiseaseInfoCommonQueryAction.do",null,"help:no;status:no;location:no;dialogWidth:50;dialogHeight:30");
	if(rs){
		odin.setSelectValue("aka1201",rs.aka121);
		document.all.aka121.value=rs.aka121;
		document.all.aka120.value=rs.aka120;
		document.all.aae190.value=document.all.aka121.value;
	}
}

function doTime(obj){
	doChangeDate(obj);
	checktime(); 
}
function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}
function checkaae031(obj){
	var aae031=obj.value;
	aae031=aae031.replace(/\s|\-/g, "");//去掉所有空格及"-"
	if(aae031>0){
		var aae030=document.all.aae030.value.replace(/\s|\-/g, "");
		if (aae031<aae030){
			alert("失效时间不能小于开始时间");
			document.all.aae031.value='';
			return;
		}
		doChangeDate(obj);
	}
}
//////////////对时间格式的控制///////////////////
function doChangeDate(obj){
	var date=obj.value;
	date=date.replace(/\s|\-/g, "");//去掉所有空格及"-"
	date = Date.parseDate(date,'Ymd');
	obj.value = date.format('Y-m-d');
}
//信息更新
function doUpdate(){
	var aaz267=document.all.aaz267.value;
	if(aaz267==null || aaz267=='' || aaz267<=0 ){
		odin.alert("请选择记录修改之后再进行更新操作");
		return;
	}
	checkrepeat();
}
//信息保存
function doSave(){
	document.all.aaz267.value="";
	checkrepeat();
}
function checkrepeat(){
	if(document.all.aac001.value.replace(/(^\s*)|(\s*$)/g, "").length<1){
		alert("请先选择人员");
		odin.setSelectValue('aka083',"");
		return;
	}
	var chrDTO={}
		chrDTO.aac001=document.all.aac001.value;
		chrDTO.aaz267=document.all.aaz267.value;
	    chrDTO.aae030=document.all.aae030.value.replace(/-/g,"");
		chrDTO.aae031=document.all.aae031.value.replace(/-/g,"");
		chrDTO.flaglbf=MDParam.param2;
		chrDTO.aka083=document.all.aka083.value;   
	    chrDTO.eae020='27';//判断是否老办法人员
		chrDTO.aaz294=document.all.aaz294.value;
    checkPatRelReg(chrDTO,succfun1,null,null,null);

}
function succfun1(response){
	if(response.data.l1>0){
  		alert("此段时间已存在同一医疗机构的登记记录");
  		document.all.aae031.value="";
  		return;
  	}
  	else if(response.data.lbfflag>0){
  		odin.confirm("该人员为老办法人员，请注意！选'确定'继续保存，否则选'取消'",docheck,"提示");
  	}
  	else{
		save();
  	}
}
function docheck(btn){
	if(btn=="ok"){
		save();	
    }
    else{
    	odin.reset();
    }
}
/**
 * 点击保存
 */
function save(){
   if(document.all.akc1721.value.replace(/(^\s*)|(\s*$)/g, "").length<1){
     	alert("转入医院不能为空！");
	    return false;
    }
	if(document.all.aac001.value==""){
     	alert("请选择人员！");
	    return false;
    }   
    if(document.all.aka120.value==""){
     	alert("疾病编号不能为空！");
	    return false;
    }   
//    if(document.all.aae044.value==document.all.akc1721.value){
//     	alert("转出医院不能与原医院相同！");
//	    return false;   
//    }  
    if(document.all.aac001.value==null){
     	alert("请输入人员信息！");
	    return false;
    }
    
    var eac101 = document.all.eac101.value;
    if(eac101 != null && eac101!=''){
    	if(eac101.length != 11){
    		alert("医保联系手机长度必须为11位");
    		return false;
    	}
    }
    
    document.all.akc172.value ;
    document.all.flag.value="1";  
    document.all.aae140.value =MDParam.param1;
	odin.submit(document.all.egrHosForm,success,null);
}

function audit(){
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
	  	   return false;
	  	}else{
			odin.getGridJsonData("grid1");
			document.all.sh.value="1";
			odin.submit(document.all.EgressHospitalizeSHForm,auditsuccess,null);
	  	}
}

function auditsuccess(response){
	alert("审核成功!"); 
}

function audit1(){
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
	  	   return false;
	  	}else{
			odin.getGridJsonData("grid1");
			document.all.sh.value="2";
			odin.submit(document.all.EgressHospitalizeSHForm,auditsuccess,null);
	  	}
}



/**
 *点击 删除 
 */
function deleteInfo(){
	if(document.all.aka084.value=="1"){
		alert("该记录已使用，不允许删除!");
		return false;
	}
	document.all.flag.value="2";
	odin.submit(document.all.egrHosForm,deletesuccess,null);
}

function deletesuccess(){
	alert("删除成功");
	var aac001=document.all.aac001.value;
	checkMsg(aac001,MDParam.param1,isTheBodySuccess,null);
}

function checkItem(e){
    var grid = e.grid;
    var field = e.field;
    var row = e.row;
    var column = e.column;
    var rowData = grid.store.getAt(row);
    var value=odin.ext.getCmp('grid1').store.getAt(row).get('aka084');
    if(value=="1"){
		e.cancel=true;
    }
    var aae140 = rowData.get('aae140');
    if(field == 'aaa157'){
		odin.loadDataForSelectStore('aae140_filter','AAA157',aae140,null);
    }
}

function doDbClick(grid,rowIndex,event){
	var ds=grid.store.data;
//	if(ds.itemAt(rowIndex).get("aka084") == '1'){
//		alert("单据号已使用，不能修改！");
//		return null; 
//
//	}	
	document.all.aaz294.value=ds.itemAt(rowIndex).get("aaz294");   	
	document.all.aaz308.value=ds.itemAt(rowIndex).get("aaz308");
	document.all.aaz267.value=ds.itemAt(rowIndex).get("aaz267");
    document.all.aka121.value=ds.itemAt(rowIndex).get("aka121");
    document.all.aka120.value=ds.itemAt(rowIndex).get("aka120");
	document.all.aae030.value=ds.itemAt(rowIndex).get("aae030");
	document.all.aae031.value=ds.itemAt(rowIndex).get("aae031");
	document.all.akc172.value=ds.itemAt(rowIndex).get("akc172");
	if(ds.itemAt(rowIndex).get("aaz286")!=null){
    	document.all.aaz286.value=ds.itemAt(rowIndex).get("aaz286");
	}	
	odin.setSelectValue("aae044",ds.itemAt(rowIndex).get("aae044"));
	odin.setSelectValue("akc1721",ds.itemAt(rowIndex).get("akc172"));
	odin.setSelectValue("akf001",ds.itemAt(rowIndex).get("akf001"));
	document.all.aae190.value=ds.itemAt(rowIndex).get("aae190");
//	document.all.eke072.value=ds.itemAt(rowIndex).get("eke072");
	odin.setSelectValue("aka1201",ds.itemAt(rowIndex).get("aka121"));
	odin.setSelectValue("aka083",ds.itemAt(rowIndex).get("aka083"));
	odin.setSelectValue("akb022_1",ds.itemAt(rowIndex).get("akb022_1"));
	odin.setSelectValue("akb022_2",ds.itemAt(rowIndex).get("akb022_2"));
	if(ds.itemAt(rowIndex).get("aae013")=='首诊'){
    	odin.setSelectValue("aae013",'1');    
	}
	else{
    	odin.setSelectValue("aae013",'2');    
	}
	document.all.eka010.value=ds.itemAt(rowIndex).get("eka010");
}

function query(){
	
}


function clear1(){
    odin.ext.getCmp('grid1').store.removeAll();
    document.all.aaz286.value="";
	document.all.aaz267.value="";
    document.all.aka120.value="";
	document.all.aae030.value="";
	document.all.aae031.value="";
	document.all.akc172.value="";
	odin.setSelectValue("aka083",null);
	odin.setSelectValue("aae044",null);
	odin.setSelectValue("akc1721",null);
	odin.setSelectValue("akf001",null);	
	document.all.aae190.value="";
//	document.all.eke072.value="";
	odin.setSelectValue("aka121",null);
	odin.setSelectValue("akb022_1",null);
	odin.setSelectValue("akb022_2",null);
	odin.setSelectValue("akb022_1",null);
	odin.setSelectValue("akb022_2",null);
}

function checktime(){
	var temp=document.all.aae013.value;
	var aae030=document.all.aae030.value.replace(/\s|\-/g, "");
	var d = Date.parseDate(aae030,'Ymd');
	if(temp=='1'&&temp!=null&&temp!=''){
//		var fDate=new Date(d.valueOf()+7*24*60*60*1000);
		var fDate=new Date(d.valueOf());
		fDate.setMonth(fDate.getMonth()+12);
		document.all.aae031.value=fDate.format("Y-m-d");
	}
	if(temp=='2'&&temp!=null&&temp!=''){
//		var fDate=new Date(d.valueOf()+1*24*60*60*1000);
		var fDate=new Date(d.valueOf());
		fDate.setMonth(fDate.getMonth()+12);
		document.all.aae031.value=fDate.format("Y-m-d");
	}
}

/**
 * 点击打印
 */

function printInfo(){
	var aae013=document.all.aae013.value;
	var aaz267=document.all.aaz267.value;
	if(aaz267==""||aaz267==null){
		alert("请选择数据");
		return false;
	}
	if(aae013=='1'||aae013=='首诊'){
		aae013='1';
		odin.billPrint("JX03010033","","aaz267 "+aaz267+" aae013 "+aae013,true);
	}
	else{
		aae013='2';
		odin.billPrint("JX03010035","","aaz267 "+aaz267+" aae013 "+aae013,true);
	}
}


function oncle(obj){
	if(obj.value==""){
   		document.all.aaz286.value=""; 
  		odin.setSelectValue("aae044","");
  	}
}

function printInfo1(){
	var aaz267=document.all.aaz267.value;
	if(aaz267==""||aaz267==null){
		alert("请选择数据");
		return false;
	}
	odin.billPrint("JX03010105","","aaz267 "+aaz267,true);
}  



