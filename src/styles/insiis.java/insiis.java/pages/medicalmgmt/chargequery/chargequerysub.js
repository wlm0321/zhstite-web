var obj = window.dialogArguments;
function doInitWin(){
    document.all.aaz273.value=obj.aaz273;
    document.all.aaa027.value=obj.aaa027;
    document.all.akb070.value=obj.akb070;
    document.all.akb071.value=obj.akb071;
    document.all.ekb020.value=obj.ekb020;
    document.all.ekb027.value=obj.ekb027;


}
function save1(){
	/*var aaz273 = document.all.aaz273.value;
    var aaa027 = document.all.aaa027.value;
    var akb070 = document.all.akb070.value;
    var akb071 = document.all.akb071.value;
    var ekb020 = document.all.ekb020.value;
    var ekb027 = document.all.ekb027.value;
	
	var obj={};
	obj.aaz273 = aaz273;
	obj.aaa027 = aaa027;
	obj.akb070 = akb070;
	obj.akb071 = akb071;
	obj.ekb020 = ekb020;
	obj.ekb027 = ekb027;
	update(obj,dosuccess,null);
	*/
	odin.submit(document.all.ChargequeryForm,doSaveSuccess,null);
}
function doSaveSuccess(){
	alert("保存成功");
}


