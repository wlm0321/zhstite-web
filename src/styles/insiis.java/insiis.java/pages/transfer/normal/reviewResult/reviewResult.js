function query(){

var sql="select aaz341 aaz341f,aab301 aab301f,aae408 aae408f,aac003 aac003f,aac002 aac002f,aac010 aac010f,aab300 aab300f,aae006 aae006f,aae005 aae005f,aae036 aae036f from SBPZ_BPT_IC87 where aae408 not in(select aae408 from SBPZ_BPT_IC88)";
		odin.loadPageGridWithQueryParams("grid1",{querySQL:sql,sqlType:"SQL"});

}

function getBptic87success(response){
document.all.aae408.value=response.data.aae408;
document.all.aac003.value=response.data.aac003;
document.all.aac002.value=response.data.aac002;
odin.setSelectValue("aac004",response.data.aac004);
odin.setSelectValue("aab299",response.data.aab299);
odin.setSelectValue("aab301",response.data.aab301);
odin.setSelectValue("aae140",response.data.aae140);
odin.setSelectValue("aae241",response.data.aae241);
odin.setSelectValue("aae005",response.data.aae005);


}

	function getChangeInfo(grid,rowIndex,e){
       var aaz341=grid.store.data.itemAt(rowIndex).get("aaz341f");
       var aae408=grid.store.data.itemAt(rowIndex).get("aae408f");
        if(aaz341.length==0&&aae408.length==0){
          alert("请输入系统跟踪流水号或申请表编号");
          return false;
          }
        getBptic87(aaz341,aae408,getBptic87success,null);
	}

function aae540Onchange(){
var aae540=document.all.aae540.value;
if(aae540=='1'){
getaae270(getaae270succ,null);
document.getElementById("aae360").disabled=true;
}else{
document.all.aae270.value="";
document.getElementById("aae270").disabled=true;
document.getElementById("aae360").disabled=false;
}
}

function getaae270succ(response){
document.all.aae270.value=response.data;
}

    
function changeaae036(){
	var aae=document.all.aae036f.value;
	document.all.aae036.value=aae.replace(/-/g,"");
}
function save(){
var aae540=document.all.aae540.value;
var aae270=document.all.aae270.value;
var aae360=document.all.aae360.value;
if(aae540!=null&&aae540!=''){
if(aae540=='1'){
  if(aae270==null||aae270==''){
  alert("选择受理时，需填写联系函编号！");
  return false;
  }
}else{
  if(aae360==null||aae360==''){
    alert("选择不受理时，需填写不受理原因！");
    return false;
  }
}
var str="";
var aac002=document.all.aac002.value;
var aac003=document.all.aac003.value;
var aab301=document.all.aab301.value;
var aae005=document.all.aae005.value;

str="身份证："+aac002+";姓名："+aac003+";行政区划代码："+aab301+";联系电话:"+aae005;
    document.all.str.value=str;

}
odin.submit(reviewResultForm,saveSucc,null);
}
function saveSucc(response){
	alert("保存成功");
	odin.reset();	
}
function saveFail(response){
	alert(response.data);
	if(response.data=="该人没有企业养老")
	odin.reset();	
}

function clear(){
odin.reset();
}



