function save1(){
	document.all.aae013_save.value="1";
	save();	
}

function save2(){
	document.all.aae013_save.value="0";
	save();	
}

function save(){
	var gridStore=Ext.getCmp("grid").store;
     	
  		odin.getGridJsonData("grid");
	odin.submit(document.LandlessTmpNoteForm,saveInfoSuccess,null);
}

function saveInfoSuccess(){
 	alert("操作成功");
 	onQuery();
}

function saveInfofail(){
}

function onQuery(){
	var dto={};
	dto.aac147=document.all.aac147.value;
	query(dto,querysucc,queryfail);
}

function querysucc(response){
		document.all.bab107.value=response.data.bab107;
		document.all.bab110.value=response.data.bab110;
		//document.all.bac148.value=response.data.bac148;
		//document.all.aac049.value=response.data.aac049;
		//document.all.aab301_bzd.value=response.data.aab301;
		//document.all.aaf013.value=response.data.aaf013;
		//document.all.aaf030.value=response.data.aaf030;
		//document.all.bae332.value=response.data.bae332;
		odin.setSelectValue("bae333",response.data.bae333);
		odin.setSelectValue("bac150",response.data.bac150);
		//document.all.aae013_bzd.value=response.data.aae013;
		var gridStore=Ext.getCmp("grid").store;
  		var gridData=new Array(response.data.bc15tmpList.length);
  		for(var i=0;i<response.data.bc15tmpList.length;i++){
  			gridData[i]=new Ext.data.Record({});
  			gridData[i].data.check=false;
  			gridData[i].data.baz218 =response.data.bc15tmpList[i].baz218;
  			gridData[i].data.baz216 =response.data.bc15tmpList[i].baz216;
			gridData[i].data.rac001 =response.data.bc15tmpList[i].rac001 ;
			gridData[i].data.aac147 =response.data.bc15tmpList[i].aac147 ;
			gridData[i].data.aac003 =response.data.bc15tmpList[i].aac003 ;
			gridData[i].data.aaa027 =response.data.bc15tmpList[i].aaa027 ;
			gridData[i].data.aab301 =response.data.bc15tmpList[i].aab301 ;
			gridData[i].data.modify_time=response.data.bc15tmpList[i].modify_time;
			gridData[i].data.bac150 =response.data.bc15tmpList[i].bac150 ;
			gridData[i].data.aac001 =response.data.bc15tmpList[i].aac001 ;
			gridData[i].data.clbz =response.data.bc15tmpList[i].clbz ;
			gridData[i].data.aae013 =response.data.bc15tmpList[i].aae013 ;
  			}	
  			gridStore.removeAll();
			gridStore.add(gridData);
}
function queryfail(){
	odin.confirm('该人员不是整改人员',showResult2,'提示');
	
}
function showResult2(){
odin.reset();
}


function checkPersonInfo(response){
		document.all.aac147.value=response.aae135;
		document.all.aac001.value=response.aac001;
		document.all.aac003.value=response.aac003;
		onQuery();
	}

