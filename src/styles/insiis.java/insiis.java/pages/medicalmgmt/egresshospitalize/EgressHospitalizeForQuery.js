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

function getEac101ybSuccess(response){
	if(response.data !=null && response.data != "" ){
		document.all.eac101.value = response.data;
	}
}
function getaae014ybSuccess(response){
	if(response.data !=null && response.data != "" ){
		document.all.aae014.value = response.data;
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
    	gridData[i].data.aae013 = (response.data.kc20List[i])[24] ;    	
    	gridData[i].data.operatorname= (response.data.kc20List[i])[25];	    	
    	gridData[i].data.aae036= (response.data.kc20List[i])[26];	
	}
	gridStore.removeAll();
	gridStore.add(gridData);
	
	ds=gridStore.data;
	if(response.data.kc20List.length==0){
		
		return;
	}
	document.all.aaz294.value=ds.itemAt(0).get("aaz294");
    document.all.aaz286.value=ds.itemAt(0).get("aaz286");
	document.all.aaz267.value=ds.itemAt(0).get("aaz267");
    document.all.aka121.value=ds.itemAt(0).get("aka121");
    document.all.aka120.value=ds.itemAt(0).get("aka120");
	document.all.aae030.value=ds.itemAt(0).get("aae030");
	document.all.aae031.value=ds.itemAt(0).get("aae031");
	document.all.akc172.value=ds.itemAt(0).get("akc172");
	
	odin.setSelectValue("aae044",ds.itemAt(0).get("aae044"));
	odin.setSelectValue("akc1721",ds.itemAt(0).get("akc172"));
	odin.setSelectValue("akf001",ds.itemAt(0).get("akf001"));	
	document.all.aae190.value=ds.itemAt(0).get("aae190");
//	document.all.eke072.value=ds.itemAt(0).get("eke072");
	odin.setSelectValue("aka1201",ds.itemAt(0).get("aka121"));
	odin.setSelectValue("aka083",ds.itemAt(0).get("aka083"));
	odin.setSelectValue("akb022_1",ds.itemAt(0).get("akb022_1"));
	odin.setSelectValue("akb022_2",ds.itemAt(0).get("akb022_2"));
	document.all.eka010.value=ds.itemAt(0).get("eka010");
	

}
function openQuery(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do",null,"help:no;status:yes;dialogWidth:55;dialogHeight:38");	
	if(rs){
		document.all.aaz286.value=rs.aaz107;
		odin.setSelectValue('aae044',rs.aae044);
		document.all.akb0201.value=rs.akb020;	
	}	
}

function  checkrepeat(){
	if(document.all.aac001.value.replace(/(^\s*)|(\s*$)/g, "").length<1){
		alert("请先选择人员");
		 	odin.setSelectValue('aka083',"");
		return;
	}
			var chrDTO={}

	chrDTO.aac001=document.all.aac001.value;
 
	chrDTO.aaz267=document.all.aaz267.value;
	 chrDTO.aka083=document.all.aka083.value;
	 
   
 checkPatRelReg(chrDTO,succfun1,null,null,null);
		
}

function success(response){
	alert("操作成功!"); 
	if(response.data!=null){
 
	var aac001=document.all.aac001.value;
	 
	
	checkMsg(aac001,MDParam.param1,isTheBodySuccess,null);
	}
	odin.formClear(egrHosForm);
	document.all.aac001.value=aac001;
}
  function getInfo(record,index){
 // alert("12121111111111111111111111111111111111");
	document.all.aaz286.value=record.get('key'); 
	odin.setSelectValue("aae044",record.get('value'))
		 
}
  function succfun1 (response){
  	if(response.data.l1>0){
  		alert("此段时间已存在未使用转院记录");
  		odin.setSelectValue("aka083","");
  	}
  }
 

function getInfo1(record,index){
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
	}
}
	
	function hossave(obj){
	 
	 
 
	 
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
	var thisTime = obj.value.replace(/-/g,"");
	if(thisTime==""){
		obj.value="";
	}else{
		obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
	}
	 
}
  

function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}

function save(){
   if(document.all.akc1721.value.replace(/(^\s*)|(\s*$)/g, "").length<1){
     	alert("转入医院不能为空！");
	    return false;
    }
	if(document.all.aac001.value==""){
     	alert("请选择人员！");
	    return false;   
    }
//	if(document.all.aae044.value.replace(/(^\s*)|(\s*$)/g, "").length<1){
//     	alert("转出医院不能为空！");
//	    return false;   
//    }
    if(document.all.aka120.value==""){
     	alert("疾病编号不能为空！");
	    return false;   
    }
    
    if(document.all.aae044.value==document.all.akc1721.value){
     	alert("转出医院不能与原医院相同！");
	    return false;   
    }
    
    
   
    if(document.all.aac001.value==null){
     	alert("请输入人员信息！");
	    return false;
    }

    document.all.akc172.value ;
    document.all.flag.value="1";
   
    document.all.aae140.value =MDParam.param1;

	odin.submit(document.all.egrHosForm,success,null);
}

function deleteInfo(){
 
	if(document.all.aka084.value=="1"){
		alert("该记录已使用，不允许删除!");
		return false;
		}
	document.all.flag.value="2";

	odin.submit(document.all.egrHosForm,success,null);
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
//	}
	document.all.aaz294.value=ds.itemAt(rowIndex).get("aaz294");
    document.all.aaz286.value=ds.itemAt(rowIndex).get("aaz286");
	document.all.aaz267.value=ds.itemAt(rowIndex).get("aaz267");
    document.all.aka121.value=ds.itemAt(rowIndex).get("aka121");
    document.all.aka120.value=ds.itemAt(rowIndex).get("aka120");
	document.all.aae030.value=ds.itemAt(rowIndex).get("aae030");
	document.all.aae031.value=ds.itemAt(rowIndex).get("aae031");
	document.all.akc172.value=ds.itemAt(rowIndex).get("akc172");
	
	odin.setSelectValue("aae044",ds.itemAt(rowIndex).get("aae044"));
	odin.setSelectValue("akc1721",ds.itemAt(rowIndex).get("akc172"));
	odin.setSelectValue("akf001",ds.itemAt(rowIndex).get("akf001"));	
	document.all.aae190.value=ds.itemAt(rowIndex).get("aae190");
//	document.all.eke072.value=ds.itemAt(rowIndex).get("eke072");
	odin.setSelectValue("aka1201",ds.itemAt(rowIndex).get("aka121"));
	odin.setSelectValue("aka083",ds.itemAt(rowIndex).get("aka083"));
     
     
     	 odin.setSelectValue("akb022_1",ds.itemAt(0).get("akb022_1"));
		odin.setSelectValue("akb022_2",ds.itemAt(0).get("akb022_2"));
	document.all.eka010.value=ds.itemAt(rowIndex).get("eka010");


}


function query(){}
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
}


