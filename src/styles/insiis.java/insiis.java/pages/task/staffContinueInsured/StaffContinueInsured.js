function query(){
	
	var projid = "1";
	
	projidQuery(projid,projidQueryResult,null);
	
}

function register(){
	document.all.bjjg.value = "10";
	if(document.all.bac132.value == "1"){
		if(document.all.bac121.value != null && document.all.bac122.value != null){
			odin.submit(document.all.GinsengProtectRegistrationForm,registerResult,null);
		}else{
			alert("补缴时补缴开始年月和结束年月不能为空");
		}
	}else{
			odin.submit(document.all.GinsengProtectRegistrationForm,registerResult,null);
	}
	
}


function projidQueryResult(response){
	
	var grid1Store=Ext.getCmp("grid1").store;
	var grid1Data=new Array(response.data.length);
	var len = 0;
	for(var i=0;i<response.data.length;i++){
		var aab301 = (response.data[i]).aab301;
		if(document.all.aab301.value == aab301){
			len = len + 1;
			grid1Data[i]=new Ext.data.Record({});
			grid1Data[i].data.projid=(response.data[i]).projid;
			grid1Data[i].data.aac002=(response.data[i]).aac002;
			grid1Data[i].data.aac003=(response.data[i]).aac003;
			grid1Data[i].data.aae005=(response.data[i]).aae005;
			grid1Data[i].data.aab301=(response.data[i]).aab301;
			grid1Data[i].data.bab010=(response.data[i]).bab010;
			grid1Data[i].data.aae006=(response.data[i]).aae006;
			grid1Data[i].data.bkc124=(response.data[i]).bkc124;
			grid1Data[i].data.bac132=(response.data[i]).bac132;
			grid1Data[i].data.bac121=(response.data[i]).bac121;
			grid1Data[i].data.bac122=(response.data[i]).bac122;
			grid1Data[i].data.bac133=(response.data[i]).bac133;
			grid1Data[i].data.bac134=(response.data[i]).bac134;
			grid1Data[i].data.bac161=(response.data[i]).bac161;
			grid1Data[i].data.bae040=(response.data[i]).bae040;
			grid1Data[i].data.bae041=(response.data[i]).bae041;
			grid1Data[i].data.bae042=(response.data[i]).bae042;
			grid1Data[i].data.bke330=(response.data[i]).bke330;
			grid1Data[i].data.aac058=(response.data[i]).aac058;
			grid1Data[i].data.aac001=(response.data[i]).aac001;
		}
	}
	
	var grid1Data2 = new Array(len);
	var index = 0;
	for(var i=0;i<grid1Data.length;i++){
		if(grid1Data[i] != null){
			grid1Data2[index] = grid1Data[i];
			index = index + 1;
		}
	}
	
	grid1Store.removeAll();
	grid1Store.add(grid1Data2);
	
}

function paddingData(grid,rowIndex,event){
	
	var grid1 = Ext.getCmp('grid1').store;
	
	document.all.projid.value = grid1.getAt(rowIndex).get('projid');
	document.all.bab010.value = grid1.getAt(rowIndex).get('bab010');
	odin.setSelectValue("bac133",grid1.getAt(rowIndex).get('bac133'));
	odin.setSelectValue("bac134",grid1.getAt(rowIndex).get('bac134'));
	odin.setSelectValue("bac161",grid1.getAt(rowIndex).get('bac161'));
	document.all.bae040.value = grid1.getAt(rowIndex).get('bae040');
	document.all.bae041.value = grid1.getAt(rowIndex).get('bae041');
	document.all.bae042.value = grid1.getAt(rowIndex).get('bae042');
	odin.setSelectValue("bke330",grid1.getAt(rowIndex).get('bke330'));
	document.all.aac002.value = grid1.getAt(rowIndex).get('aac002');
	document.all.aac003.value = grid1.getAt(rowIndex).get('aac003');
	odin.setSelectValue("aac058",grid1.getAt(rowIndex).get('aac058'));
	document.all.aae005.value = grid1.getAt(rowIndex).get('aae005');
	document.all.aae006.value = grid1.getAt(rowIndex).get('aae006');
	document.all.bkc124.value = grid1.getAt(rowIndex).get('bkc124');
	odin.setSelectValue("bac132",grid1.getAt(rowIndex).get('bac132'));
	
	if(document.all.bac132.value == "" || document.all.bac132.value == null){
		odin.setSelectValue("bac132","0");
	}
	
	document.all.bac121.value = grid1.getAt(rowIndex).get('bac121');
	document.all.bac122.value = grid1.getAt(rowIndex).get('bac122');
	document.all.aac001.value = grid1.getAt(rowIndex).get('aac001');
	
}

function registerResult(){
	alert("登记成功");
}

function cancellation(){
	document.all.bjjg.value = "09";
	odin.submit(document.all.GinsengProtectRegistrationForm,registerResult,null)
}

