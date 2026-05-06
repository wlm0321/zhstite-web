function clear(){
	odin.reset();
}

function compute(){
	
}

function save(){
	odin.getGridJsonData("grid");
	odin.submit(document.undergraduateBatchInsureForm, saveSucc, null);
}

function saveSucc(){
	alert("保存成功！");
	odin.reset();
}

function query(){
	
}

function excuteExcel(){
	var gridData=readExcel("8");
	var rs = new Array(gridData.length-1);
    if(gridData!=null){
	  	for(var i=1;i<gridData.length;i++){
	  		rs[i-1]=new Ext.data.Record({});
	  		rs[i-1].data.eac121=gridData[i][0];//序号
	  		rs[i-1].data.aae135=gridData[i][1];//身份证
	  		rs[i-1].data.aac003=gridData[i][2];//姓名
	  		rs[i-1].data.aac004=gridData[i][3];//性别
	  		rs[i-1].data.eac117=gridData[i][4];//系
	  		rs[i-1].data.eac118=gridData[i][5];//年级
	  		rs[i-1].data.eac119=gridData[i][6];//班级
	  		rs[i-1].data.eac120=gridData[i][7];//班主任
	  	}		  		
	}
	var gridStore = Ext.getCmp("grid").store;
	gridStore.removeAll();
  	gridStore.add(rs);
}

function print(){
  	odin.billPrint("YW01010095","","eac116 "+document.all.eac116.value
  	+" aae001 "+document.all.aae001.value,true);
}

