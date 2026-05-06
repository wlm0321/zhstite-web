
function checkRetrieAdminAudit(response){
  odin.ext.getCmp('kc44').store.removeAll();
  document.all.aac001.value = response.aac001;
  document.all.eac001.value = response.eac001;
    document.all.aac003.value = response.aac003;
    onQuery();
}
function qingKong(){
  odin.reset();
}
function openToStop(grid,rowIndex,event){
  var ds=grid.store.data;
  var row= rowIndex;
  document.all.aac001.value=ds.itemAt(rowIndex).get("aac001");
  document.all.aac003.value=ds.itemAt(rowIndex).get("aac003");
  document.all.eac001.value=ds.itemAt(rowIndex).get("eac001");
  document.all.aaz237.value=ds.itemAt(rowIndex).get("aaz237");
  document.all.aae013.value=ds.itemAt(rowIndex).get("aae013");
  var aae030=ds.itemAt(rowIndex).get("aae030");
  document.all.aae030.value=aae030.substr(0,4)+"-"+aae030.substr(4,2)+"-"+aae030.substr(6,2);
  var aae031=ds.itemAt(rowIndex).get("aae031");
  document.all.aae031.value=aae031.substr(0,4)+"-"+aae031.substr(4,2)+"-"+aae031.substr(6,2);
  document.all.eke007.value=ds.itemAt(rowIndex).get("eke007");
  document.all.eke008.value=ds.itemAt(rowIndex).get("eke008");
}

function doTime(obj){
  var thisTime = c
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
  var aae031=obj.value.replace(/-/g,"");
  if(aae031<document.all.aae030.value){
    alert("开始时间不能大于结束时间！");
    obj.value="";
  }
}

function doTab(obj){
  if(window.event.keyCode == "0x09"){
    doTime(obj);
  }
}

function onQuery(){
    var aac001 = document.all.aac001.value;
    if (aac001==null || aac001==""){
      alert("请选择人员");
      return false;
    }
    var sql = "select aaz237,a.aac001,eac001,aac003,aae135,aae030,aae031,eke007,eke008,b.aae013" +
      " from kc44 b,ac01 a where b.aac001=a.aac001 and aae100='1' and aae016='1'";
  if(aac001!=null&&aac001!=""&&aac001!='null'){
    sql =sql+ " and b.aac001 ="+aac001;
   }
   var params = {};
     params.querySQL = sql;
     params.sqlType = "SQL";
   odin.loadPageGridWithQueryParams('kc44', params);
}
//修改
function doChange(){
  document.all.flag.value='1';
  document.all.flagname.value='修改';
  if(confirm("是否确认修改？")){
    odin.submit(document.all.KmnRegHosForm,doSaveSuccess,null);
  }
}
//新增
function doSave(){
  document.all.flag.value='1';
  document.all.flagname.value='新增';
  document.all.aaz237.value=0;
  odin.submit(document.all.KmnRegHosForm,doSaveSuccess,null);
}
//删除
function doDelete(){
  document.all.flag.value='2';
  document.all.flagname.value='删除';
  odin.submit(document.all.KmnRegHosForm,doSaveSuccess,null);
}
function doSaveSuccess(){
  alert("保存成功！");
  onQuery();
  document.all.aae030.value='';
  document.all.aae031.value='';
  document.all.aaz237.value=0;
}

function printInfo(){
	var aae013=document.all.aae013.value;
	var aaz237=document.all.aaz237.value;
	if(aaz237==""||aaz237==null){
		alert("请选择数据");
		return false;
	}
	odin.billPrint("JX03010101","","aaz237 "+aaz237,true);
}

  

