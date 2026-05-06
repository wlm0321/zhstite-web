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

	odin.formClear(document.all.RegisterhospitalForm);
	
	var aac001=response.aac001;
    var aac003=response.aac003;
	
    document.all.aac001.value=aac001;
    document.all.aac003.value=aac003;
 	//判断是否重复登记
    checkMsg(aac001,MDParam.param1,isTheBodySuccess,null);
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
		if((response.data.kc20List[i])[1].aka084==""){
  			gridData[i].data.aka084=0;
  			}else{
  		gridData[i].data.aka084=(response.data.kc20List[i])[1].aka084;
  		}
  	     gridData[i].data.aaz267=(response.data.kc20List[i])[1].aaz267;
		 gridData[i].data.aka084=(response.data.kc20List[i])[1].aka084;
		 gridData[i].data.aaz308=(response.data.kc20List[i])[1].aaz308;
		 var aae030=(response.data.kc20List[i])[1].aae030;
		
		 var aae031=(response.data.kc20List[i])[1].aae031;
		 var a= aae030.toString().substr(0,4)+"-"+aae030.toString().substr(4,2)+"-"+aae030.toString().substr(6,2);
         var b= aae031.toString().substr(0,4)+"-"+aae031.toString().substr(4,2)+"-"+aae031.toString().substr(6,2); 
		gridData[i].data.aae030=a;
		
		gridData[i].data.aae031= b;
		
		gridData[i].data.aae044=(response.data.kc20List[i])[2].aae044;
		gridData[i].data.aaz286=(response.data.kc20List[i])[0].aaz286;
		gridData[i].data.akb041=(response.data.kc20List[i])[0].akb041;
		gridData[i].data.aaz294=(response.data.kc20List[i])[0].aaz294;
		gridData[i].data.ake017=(response.data.kc20List[i])[0].ake017;
		gridData[i].data.akc172=(response.data.kc20List[i])[0].akc172;
		
		gridData[i].data.aka120=(response.data.kc20List[i])[0].aka120;
		
		gridData[i].data.aka121=(response.data.kc20List[i])[0].aka121;
		
		gridData[i].data.akf001=(response.data.kc20List[i])[0].akf001;
		gridData[i].data.aae190=(response.data.kc20List[i])[0].aae190;
		gridData[i].data.eke072=(response.data.kc20List[i])[0].eke072;
		gridData[i].data.aae016=(response.data.kc20List[i])[1].aae016;
		
		
		gridData[i].data.aka083=(response.data.kc20List[i])[1].aka083;
		}
		
	 
	gridStore.removeAll();
	gridStore.add(gridData);

}

    function doReset(){
    	odin.reset();
    }
    
function openQuery(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do",null,"help:no;status:yes;dialogWidth:50;dialogHeight:35");	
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
	odin.formClear(RegisterhospitalForm);
	document.all.aac001.value=aac001;
}
  function getInfo(record,index){
  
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
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do",null,"help:no;status:yes;dialogWidth:50;dialogHeight:35");	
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
  
	if(document.all.aac001.value==""){
     	alert("请选择人员！");
	    return false;   
    }
	if(document.all.aae044.value.replace(/(^\s*)|(\s*$)/g, "").length<1){
     	alert("转出医院不能为空！");
	    return false;   
    }
    if(document.all.aka120.value==""){
     	alert("疾病编号不能为空！");
	    return false;   
    }
    
    if(document.all.aae044.value==document.all.akc1721.value){
     	alert("转出医院不能与原医院相同！");
	    return false;   
    }
    
    
    if(document.all.akc1721.value.replace(/(^\s*)|(\s*$)/g, "").length<1){
     	alert("转入医院不能为空！");
	    return false;
    }
    if(document.all.aac001.value==null){
     	alert("请输入人员信息！");
	    return false;
    }

    document.all.akc172.value ;
    document.all.flag.value="1";
   
    document.all.aae140.value =MDParam.param1;

	odin.submit(document.all.RegisterhospitalForm,success,null);
}

function deleteInfo(){
 
	if(document.all.aka084.value=="1"){
		alert("该记录已使用，不允许删除!");
		return false;
		}
	document.all.flag.value="2";

	odin.submit(document.all.RegisterhospitalForm,success,null);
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
	if(ds.itemAt(rowIndex).get("aka084") == '1'){
		alert("单据号已使用，不能修改！");
		return null; 
	}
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
	document.all.eke072.value=ds.itemAt(rowIndex).get("eke072");
	odin.setSelectValue("aka1201",ds.itemAt(rowIndex).get("aka121"));
	odin.setSelectValue("aka083",ds.itemAt(rowIndex).get("aka083"));

	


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
	document.all.eke072.value="";
	odin.setSelectValue("aka121",null);
}

