function doSelect(rs){
	document.all.aac001.value =  rs.aac001;
	document.all.aae135.value =  rs.aae135;
	document.all.aac003.value =  rs.aac003;
	document.all.eac001.value =  rs.eac001;
	var aac001 =document.all.aac001.value ;
	findAc38Mx(aac001,findAc38Mxsuc,findAc38MxsucFail)
}

	function findAc38MxsucFail(response){
  	      odin.showErrorMessage(response);
  	}

function findAc38Mxsuc(response){
		document.all.yjje.value=response.data;
    document.all.thje.value=response.data*0.56;
}
function save(){
odin.submit(document.balancereturn_wForm, saveSucc, null);
}

function saveSucc(){
	odin.alert("保存成功");
	odin.reset();
}

function clear(){
		odin.reset();
}

