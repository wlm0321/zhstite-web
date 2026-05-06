canSave =false ;
var  k = 0;
var j = 0 ;
var jfnx ;
function doSelect(record){
	document.all.aac001.value = record.aac001;
	document.all.aac006.value = record.aac006;
	var aac001 = record.aac001;
	getac02(aac001,ac02Suc,fail,null);
	geticn8(aac001,icn8suc,null)
}
function icn8suc(response){
	var gridStore=Ext.getCmp("grid").store;
	var gridData = new Array();
	for(var i=0;i<response.data.length;i++){
				gridData[i]=new Ext.data.Record({});
				gridData[i].data.aac001 = (response.data[i]).aac001;
				gridData[i].data.enc001 = (response.data[i]).enc001;
				gridData[i].data.grzh = (response.data[i]).aae020;
				gridData[i].data.zfbt = (response.data[i]).aae021;
				gridData[i].data.jfbt = (response.data[i]).aae022;				
				gridData[i].data.jfnx = Math.ceil((response.data[i]).aae009/12);
				gridData[i].data.kssj = (response.data[i]).aae007;
				gridData[i].data.jssj = (response.data[i]).aae008;
	}

	gridStore.removeAll();
	gridStore.add(gridData);
	
}
function ac02Suc(response){
}

function fail(response){
	odin.showErrorMessage(response);
	odin.reset();
	
}
function doReset(){
    	odin.reset();
}
function doCount(){
	var enc001 = document.all.enc001.value;
	var aac001 = document.all.aac001.value ;
	var aaa040beg = document.all.aaa040beg.value ;
	var aaa040end = document.all.aaa040end.value  ;
	var aaa042 = document.all.aaa042.value  ;
	var grzh = document.all.grzh.value ;
	var zfbt = document.all.zfbt.value ;
	var jfbt = document.all.jfbt.value ;
	if(aac001==''){
		alert("请选择人员");	
		return false;	
	}
	if(enc001==''){
		alert("请选择人员类别");
		return false;
	}
	if(aaa040beg.length!==6){
		alert("起始日期格式不正确");
		return false;
	}
	
	if(aaa040beg.length!==6){
		alert("结束日期格式不正确");
		return false;
	}
	if(aaa042.length!==4){
		alert("年不能为空");
		return false;
	}
   		jfnx =Math.ceil(((parseInt(aaa040end/100)*12+aaa040end%100)-(parseInt(aaa040beg/100)*12+aaa040beg%100)+1)/12);	
	  document.all.jfnx.value = jfnx;
	  document.all.jfys.value = (parseInt(aaa040end/100)*12+aaa040end%100)-(parseInt(aaa040beg/100)*12+aaa040beg%100)+1;
 	icn8info(aac001,enc001,icn8infosuc,null);
		j = 1;
	canSave = true ;
}
function icn8infosuc(response){
	var enc001 = document.all.enc001.value;
	var aac001 = document.all.aac001.value ;
	var aaa040beg = document.all.aaa040beg.value ;
	var aaa040end = document.all.aaa040end.value  ;
	var aaa042 = document.all.aaa042.value  ;
	var grzh = document.all.grzh.value ;
	var zfbt = document.all.zfbt.value ;
	var jfbt = document.all.jfbt.value ;
//	if(response.data ==2){
//		alert("该人员已存在该身份数据");
//		return false;
//	}else{
		if(k==0){
		  odin.addGridRowData('grid',{aac001:aac001,enc001:enc001,kssj:aaa040beg,jssj:aaa040end,jfnx:jfnx,grzh:grzh*jfnx,zfbt:zfbt*jfnx,jfbt:jfbt*jfnx});
		k = 2;
//		}
	}
	
	
}

function save(){
		var aac001 = document.all.aac001.value;
		if(aac001 == null || aac001 == ""){
    		alert("必须先选定人员！");
    		return;
    	}	
		if(!canSave){
			alert("请先点击[计算]按钮计算待遇！");
			return;
		}
			if(j==1){
				document.all.flag.value= 1;
//  		odin.ext.getCmp('grid1').stopEditing(); 
//      	odin.getGridJsonData("grid1"); 
//     	var ab02Store=Ext.getCmp("grid1").store;
//  		var ab02Data=new Array(ab02Store.data.length);
//  		if(ab02Store.data.length==0){
//  			alert("为空，请不要点击保存");
//  			return false;
//  		}	
     	odin.submit(document.chengxiangjubaoForm,doSuc,null);
			}
}
function doSuc(){
	alert("保存成功");
	
document.all.aaa042.value      ="";
document.all.enc001.value      ="";
document.all.grzh.value        ="";
document.all.zfbt.value        ="";
document.all.jfbt.value        ="";
document.all.jfnx.value        ="";
document.all.jfys.value        ="";
document.all.aaa040end.value   ="";
document.all.aaa040begold.value="";
document.all.enc001old.value   ="";
document.all.aaa040endold.value="";
document.all.aaa040beg.value   ="";
document.all.flag.value   ="";
var aac001= document.all.aac001.value;
getac02(aac001,ac02Suc,fail,null);
	geticn8(aac001,icn8suc,null)
k=0;
j=0;
}
function update(){
		var aac001 = document.all.aac001.value;
		if(aac001 == null || aac001 == ""){
    		alert("必须先选定人员！");
    		return;
    	}	
		if(!canSave){
			alert("请先点击[修改明细]按钮计算待遇！");
			return;
		}
			if(j==2){
				document.all.flag.value= 2;
     	odin.submit(document.chengxiangjubaoForm,doSuc,null);
			}
}
function   beg(obj){
	var aac006 = document.all.aac006.value;
	var aaa040beg = document.all.aaa040beg.value;
	if(document.all.aac001.value!== ""&& document.all.aac001.value!==null){
		if((aaa040beg-parseInt(aac006/100))< 1600){
			alert("起始年龄不能小于16岁");
			document.all.aaa040beg.value='';
			return false;
		}
	}else{
		alert("请选择人员");
		document.all.aaa040beg.value='';
		return false;
	}
	var aac001 = document.all.aac001.value;
	getEac003(aac001,"12",getEac003suc,null);
	
}
function end(obj){
	var aac001 = document.all.aac001.value;
	var aac006 = document.all.aac006.value;
	var aaa040end = document.all.aaa040end.value;
	var aaa040beg = document.all.aaa040beg.value;
	var eac003 = document.all.eac003.value;
	jfnx=Math.ceil(((parseInt(aaa040end/100)*12+aaa040end%100)-(parseInt(aaa040beg/100)*12+aaa040beg%100)+1)/12);
	if(document.all.aac001.value!== ""&& document.all.aac001.value!==null){
		if(aaa040end <= aaa040beg){
			alert("结束时间不能大于开始时间");
			return false ;
		}
		if((aaa040end-parseInt(aac006/100))>6000){
			alert("结束年龄不能大于60岁");
			 document.all.aaa040end.value=''; 
			return false;
		}
//		if(jfnx+parseInt(eac003)>44){
//			alert("原在岗工作时间和实际缴费年限之和不能超过44年");
//			document.all.aaa040end.value='';
//			return false;
//		}
	}else{
		alert("请选择人员");
		document.all.aaa040end.value=''; 
		return false;
	}
}
function getEac003suc(response){
	document.all.eac003.value = response.data;
}
function clear() {
odin.reset();
}
function enc001(){
	var enc001 = document.all.enc001.value;
	var aac001 = document.all.aac001.value;
	getac10(enc001,aac001,ac10Suc,null);
}
function ac10Suc(){
	
}
function aae042(){
		var aaa042 = document.all.aaa042.value.replace(/-/g,"") ;
	if(aaa042.length ==4){
		
		     getAa02(aaa042, aa02Succ,aa02failed,null);
	}else{
		alert("时间不能为空");
		return false ;
	}
}
function aa02Succ(response){
	document.all.grzh.value = response.data[0].eaa023;
	document.all.zfbt.value = response.data[1].eaa023;
	document.all.jfbt.value = response.data[2].eaa023;
}
function aa02failed(re){
	odin.showErrorMessage(re);
	document.all.grzh.value="";
	document.all.zfbt.value="";
	document.all.jfbt.value="";
	
}
function redocount(){
		var enc001 = document.all.enc001.value;
	var aac001 = document.all.aac001.value ;
	var aaa040beg = document.all.aaa040beg.value ;
	var aaa040end = document.all.aaa040end.value  ;
	var aaa042 = document.all.aaa042.value  ;
	var grzh = document.all.grzh.value ;
	var zfbt = document.all.zfbt.value ;
	var jfbt = document.all.jfbt.value ;
	if(aac001==''){
		alert("请选择人员");	
		return false;	
	}
	if(enc001==''){
		alert("请选择人员类别");
		return false;
	}
	if(aaa040beg.length!==6){
		alert("起始日期格式不正确");
		return false;
	}
	
	if(aaa040beg.length!==6){
		alert("结束日期格式不正确");
		return false;
	}
	if(aaa042.length!==4){
		alert("年不能为空");
		return false;
	}
   		jfnx =Math.ceil(((parseInt(aaa040end/100)*12+aaa040end%100)-(parseInt(aaa040beg/100)*12+aaa040beg%100)+1)/12);	
	  document.all.jfnx.value = jfnx;
	  document.all.jfys.value = (parseInt(aaa040end/100)*12+aaa040end%100)-(parseInt(aaa040beg/100)*12+aaa040beg%100)+1;
	 if(k!=3){
	 odin.addGridRowData('grid2',{aac001:aac001,enc001:enc001,kssj:aaa040beg,jssj:aaa040end,jfnx:jfnx,grzh:grzh*jfnx,zfbt:zfbt*jfnx,jfbt:jfbt*jfnx});
	 k=3
	 }
	 
	  j = 2;
	canSave = true ;
	
	
}
function doDbClick(grid,rowIndex,event){
	ds=grid.store.data;
	odin.setSelectValue("enc001",ds.itemAt(rowIndex).get("enc001"));
	document.all.enc001old.value =ds.itemAt(rowIndex).get("enc001");
	document.all.aaa040begold.value = ds.itemAt(rowIndex).get("kssj");
	document.all.aaa040endold.value = ds.itemAt(rowIndex).get("jssj");
	document.all.aac001.value=ds.itemAt(rowIndex).get("aac001");
	document.all.aaa040beg.value=ds.itemAt(rowIndex).get("kssj");
	document.all.aaa040end.value=ds.itemAt(rowIndex).get("jssj");
	document.all.grzh.value=ds.itemAt(rowIndex).get("grzh");
	document.all.zfbt.value=ds.itemAt(rowIndex).get("zfbt");
	document.all.jfbt.value=ds.itemAt(rowIndex).get("jfbt");
	document.all.jfnx.value=ds.itemAt(rowIndex).get("jfnx");
	document.all.jfys.value=ds.itemAt(rowIndex).get("jfys");
	}


