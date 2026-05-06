//ODA Generated JavaScript Stub for OutpacientVerifyVS.java.queryFund
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryFundStub.js"></script>

var DCXX="";
var fileNameSim = "";
var sheetNameSim = "";
var querySQLSim = "";

var flagAKE003 = '1';
var mingxibiao = " Kc22 ";
var tablekc25 = " Kc25 ";
var tablekc29 = " Kc29 ";

function doinitwin(){
document.all.flag.value=obj.flag;
	if(obj.flag=='2'){
	document.all.aac001.value=obj.aac001;
  		document.all.aaz267.value=obj.aaz267;
		document.all.aka120.value=obj.aka120;
		odin.setSelectValue("aka121",obj.aka120);
		document.all.aae030.value=obj.aae030.replace("-","").replace("-","");
		document.all.aae031.value=obj.aae031.replace("-","").replace("-","");
		document.all.aac003s.value=obj.aac003s;
		document.all.aaz107.value=obj.aaz107;
		document.all.ake024.value=obj.ake024;
	    document.all.aae013.value=obj.aae013;
        odin.setSelectValue("aae044",obj.aae044);
        document.all.aka120.readOnly=true;
		document.all('aka121_combo').readOnly = true
		odin. setComboReadOnly ('aka121',true);
		odin.setDateReadOnly("aae031",true);
		document.all('aae044_combo').readOnly = true
		odin. setComboReadOnly ('aae044',true);
		document.all.aae031.readOnly=true;
		odin.setDateReadOnly("aae030",true);
		document.all.aaz267.readOnly=true;
		document.all.aaz107.readOnly=true;
		document.all.aae030.readOnly=true;
		document.all.aac003s.readOnly=true;
		document.all.ake024.readOnly=true;
	}else if(obj.flag=='1'){
	
		document.all.aac001.value=obj.aac001;
	}
	if(obj.aaz267!=""){
		query();
	}
}
function getInfo(record,index){
	document.all.aaz107.value=record.get('key'); 
	odin.setSelectValue("aae044",record.get('value'));
}
function getaka1201(){
  var aka121=document.all.aka121.value;
  document.all.aka120.value=aka121;
}

function query(){
	var aaz267=document.all.aaz267.value;
	
	var sql1="select b.ekz027,b.aaz267,a.aac001,b.ake001,b.ake002,b.aka070,b.aka061," +
        	" b.aka074,b.eke003,b.akc226,b.aka068,b.aae030,b.aae031,b.aae036,b.aae013 ";
	var sql=" from kc66 a,kc67 b where a.aaz267=b.aaz267 and to_char(sysdate,'yyyymmdd') "+
	" between b.aae030 and nvl(b.aae031,20991231) and b.aae100='1' and a.aaz267 = "+aaz267;
 	
	sql1 += sql;
//	DCXX += sql;
	var params = {};
	params.querySQL = sql1;
	params.sqlType = "SQL";
	odin.loadPageGridWithQueryParams('grid1', params);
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
	if(obj.value==""){
		return false;
	}
}
function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}



//表格编辑前事件
function getRow(e){
	var grid = e.grid;
    var record = e.record;
    var field = e.field;
    var originalValue = e.originalValue;
    var value = e.value;
    var row = e.row;
    var column = e.column;
    var cancel = e.cancel;
    var rowData = grid.store.getAt(row);
    var length = grid.store.data.length;
    document.all.rowId.value=row;
  	if(field=='eke022'){ 
  		rowData.set('eke022','');
  	}
}
//单元格编辑后事件
function queryExpItem1(e){
	var kc24ListStore=Ext.getCmp("grid1").store.data;
    var grid = e.grid;
    var record = e.record;
    var field = e.field;
    var originalValue = e.originalValue;
    var value = e.value;
    var row = e.row;
    var column = e.column;
    var cancel = e.cancel;
    var rowData = grid.store.getAt(row);
    var length = grid.store.data.length;
}
//增加一行
function doadd(){
	var aae031=document.all.aae031.value;
	var date1 = aae031;
	var yy = date1.toString().substr(0,4);
	var mm= date1.toString().substr(5,2);
	var dd= date1.toString().substr(8,2);
	var sysdate=yy+mm+dd;
	var aac001=document.all.aac001.value;
	odin.addGridRowData('grid1',{ekz027:0,aac001:aac001,ake001:'',ake002:'',aka070:'',aka061:'',aka074:'',eke003:'',akc226:'',aka068:'',aae030:sysdate,aae031:'',aae036:sysdate,aae013:'',aae100:'1'});
}
//获取目录详细信息
function getMedicineById1(record,index){
	var aac001=document.all.aac001.value;
	var ake001=record.data.ake001;
	var ake002=record.data.ake002;
	var ake002=document.all.aac001.value;
	var aaz267=document.all.aaz267.value;
	document.all.ake001.value=ake001;
	document.all.ake002.value=ake002;
	var eiDTO = {};
		eiDTO.aac001=aac001;
		eiDTO.aaz267=aaz267;
  		eiDTO.ake001=record.data.ake001;
  		eiDTO.ake002=record.data.ake002;
	getMedicineById(eiDTO,getMedicineByIdSuccess,'');
}

function getMedicineByIdSuccess(response){
 	var kc24ListStore=Ext.getCmp("grid1").store.data;
 	var kc24ListData=response.data;
 	
 	var rowItem=kc24ListStore.itemAt(document.all.rowId.value);
     	rowItem.beginEdit();
     	rowItem.set('ekz027',response.data.ekz027);
     	rowItem.set('aaz267',response.data.aaz267);
  		rowItem.set('aac001',response.data.aac001);
  		rowItem.set('ake001',response.data.ake001);
  		rowItem.set('ake002',response.data.ake002);
  		rowItem.set('aka070',response.data.aka070);
	  	rowItem.set('aka061',response.data.aka061);
	  	rowItem.set('aka074',response.data.aka074);
	  	rowItem.set('eke003',response.data.eke003);
	  	rowItem.set('akc226',response.data.akc226);
	  	rowItem.set('aka068',response.data.aka068);	
	  	rowItem.set('aae030',response.data.aae030);	
	  	rowItem.set('aae031',response.data.aae031);
	  	rowItem.set('aae036',response.data.aae036);
	  	rowItem.set('aae013',response.data.aae013);
       	rowItem.set('aae100','1'); 
	rowItem.endEdit();
}
function save(){
odin.getGridJsonData("grid1");
odin.submit(document.all.ChronicDiseaseSaveForm,savesuss,null);
}
function del (){
document.all.flag.value='9';
odin.submit(document.all.ChronicDiseaseSaveForm,delsuss,null);
}
function savesuss(){
 	alert("保存成功");
}
function delsuss(){
	alert("删除成功");
}

