function doReset(){
	odin.reset();
}

function clear(){
		var showResult = function(btn){    
			if(btn=="ok"){	
				odin.formClear(document.all.egrForm);
				document.getElementById("aae013").value = "";
			}        
		}
		odin.confirm("确定清空！",showResult,"提示!");	
	}
function doSelect(response,regdata){

	odin.formClear(document.all.injuryEgHosForm);
	
	var aac001=response.aac001;
    var aac003=response.aac003;
	
    document.all.aac001.value=aac001;
    document.all.aac003.value=aac003;
    document.all.eac001.value=response.eac001;
	
	document.all.aaz127.value = regdata.aaz127;
	document.all.alc020.value = odin.Ajax.formatDate(regdata.alc020);
    queryInfo(aac001,regdata.aaz127,queryInfoSucc,null);
} 
function queryInfoSucc(response){
	
	var gridStore=Ext.getCmp("grid1").store;
	var gridData=new Array(response.data.length); 
	for(var i=0;i<response.data.length;i++){		
		gridData[i]=new Ext.data.Record({});
		
		gridData[i].data.aaz308=response.data[i].aaz308;
		gridData[i].data.aaz127=response.data[i].aaz127;	
		gridData[i].data.alc080=response.data[i].alc080;	
		gridData[i].data.aaa025=response.data[i].aaa025;	
		gridData[i].data.aaa020=response.data[i].aaa020;	
		gridData[i].data.aae030=response.data[i].aae030;	
		
		gridData[i].data.aae031=response.data[i].aae031;	
		gridData[i].data.alc020=response.data[i].alc020;	
		gridData[i].data.akb041=response.data[i].akb041;	
		gridData[i].data.aaz294=response.data[i].aaz294;	
		gridData[i].data.ake017=response.data[i].ake017;	
		
		gridData[i].data.akc172=response.data[i].akc172;	
		gridData[i].data.aka120=response.data[i].aka120;	
		gridData[i].data.aka121=response.data[i].aka121;	
		gridData[i].data.akf001=response.data[i].akf001;	
		gridData[i].data.aae011=response.data[i].aae011;
		gridData[i].data.aae016=response.data[i].aae016;
		gridData[i].data.aka083=response.data[i].aka083;
		
//		var aae030=(response.data.kc20List[i])[4];
//		var aae031=(response.data.kc20List[i])[5];
//		var a= aae030.toString().substr(0,4)+"-"+aae030.toString().substr(4,2)+"-"+aae030.toString().substr(6,2);  
//      var b= aae031.toString().substr(0,4)+"-"+aae031.toString().substr(4,2)+"-"+aae031.toString().substr(6,2); 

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
	}	
}

function success(response){
	alert("操作成功!");
	odin.reset();
//	var aac001=document.all.aac001.value;
//	checkMsg(aac001,MDParam.param1,isTheBodySuccess,null);
//	odin.formClear(egrHosForm);
//	document.all.aac001.value=aac001;
}

  function getInfo(record,index){
	document.all.aaz286.value=record.get('key'); 
	odin.setSelectValue("aae044",record.get('value'))	 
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
    document.all.aae030s.value = document.all.aae030.value;
    document.all.aae031s.value = document.all.aae031.value;
	odin.submit(document.all.injuryEgHosForm,success,null);
}

function deleteInfo(){
	document.all.flag.value="2";
	odin.submit(document.all.injuryEgHosForm,success,null);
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
	document.all.aaz294.value=ds.itemAt(rowIndex).get("aaz294");
   
	document.all.aaz308.value=ds.itemAt(rowIndex).get("aaz308");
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
	document.all.eke072.value=ds.itemAt(rowIndex).get("eke072");
	odin.setSelectValue("aka1201",ds.itemAt(rowIndex).get("aka121"));
	odin.setSelectValue("aka083",ds.itemAt(rowIndex).get("aka083"));
	odin.setSelectValue("alc080",ds.itemAt(rowIndex).get("alc080"));
	odin.setSelectValue("aaa020",ds.itemAt(rowIndex).get("aaa020"));
	odin.setSelectValue("aaa025",ds.itemAt(rowIndex).get("aaa025"));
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

function setaaa025(){
	var alc080 =document.all.alc080.value;
	if(alc080=="0"){
		odin.setSelectValue('aaa025', "330400");
		odin.loadDataForSelectStore('aaa020','AAA020',"330400",null);
	}
}

function setaaa020(){
	var aaa025 =document.all.aaa025.value;
	odin.loadDataForSelectStore('aaa020','AAA020',aaa025,null);
}


