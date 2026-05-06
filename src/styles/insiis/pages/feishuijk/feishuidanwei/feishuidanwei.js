function setValue(){ 
	getFeiShuiDanwei(getFeiShuiDanweiSuess,null);
}

function test(){ 
	gettest1();
}

function getFeiShuiDanweiSuess(response){
	document.all.CHANNELNO.value=response.data.CHANNELNO;
	document.all.CHANNELNAME.value=response.data.CHANNELNAME;
	document.all.REGICODE.value=response.data.REGICODE;
	document.all.REGINAME.value=response.data.REGINAME;
	document.all.ENTECODE.value=response.data.ENTECODE;
	document.all.ENTENAME.value=response.data.ENTENAME;
	var feishuizhishoudto=response.data.feishuizhishoudto;
	var addStore = Ext.getCmp('list1').store;
	var addData = Array(feishuizhishoudto.length);
	
	for (var i = 0; i < feishuizhishoudto.length; i++) {
				addData[i] = new Ext.data.Record({});
				addData[i].data.CHITCODE = feishuizhishoudto[i].CHITCODE;
				addData[i].data.CHITNAME = feishuizhishoudto[i].CHITNAME
				addData[i].data.INITCODE = feishuizhishoudto[i].INITCODE;
				addData[i].data.INITNAME = feishuizhishoudto[i].INITNAME;
				addData[i].data.SECTIONCODE = feishuizhishoudto[i].SECTIONCODE;
				addData[i].data.SECTIONNAME = feishuizhishoudto[i].SECTIONNAME;
				addData[i].data.STANDARDTYPE = feishuizhishoudto[i].STANDARDTYPE;
				addData[i].data.FIXSTANDARD = feishuizhishoudto[i].FIXSTANDARD;
				addData[i].data.MAXSTANDARD = feishuizhishoudto[i].MAXSTANDARD;
				addData[i].data.MINSTANDARD = feishuizhishoudto[i].MINSTANDARD;
				
   }
	
	addStore.removeAll();
	addStore.add(addData);
}

function clear(){
	odin.reset();
}

