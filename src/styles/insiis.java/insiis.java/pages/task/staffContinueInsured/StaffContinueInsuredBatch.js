function query(){
	
	var projid = "5";
	
	projidQuery(projid,projidQueryResult,null);
	
}
function cancellation(){
	
	document.all.bjjg.value = "09";
	odin.submit(document.all.GinsengProtectRegistrationBatchForm,registerResult,null);
}

function register(){
	
	document.all.bjjg.value = "10";
	odin.getGridJsonData("grid2");  
	odin.submit(document.all.GinsengProtectRegistrationBatchForm,registerResult,null);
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
			grid1Data[i].data.ls_ds2=(response.data[i]).ls_ds2;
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
	
	var grid1=Ext.getCmp("grid1").store;
	var grid2Store=Ext.getCmp("grid2").store;
	var ls_ds2 = JSON.parse(grid1.getAt(rowIndex).get('ls_ds2'));
	
	document.all.bab010.value = grid1.getAt(rowIndex).get('bab010');
	document.all.projid.value = grid1.getAt(rowIndex).get('projid');
	document.all.ls_ds2.value = grid1.getAt(rowIndex).get('ls_ds2');
	
	var grid1Data=new Array(ls_ds2.length);
	for(var i=0;i<ls_ds2.length;i++){
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.projid=grid1.getAt(rowIndex).get('projid');
		grid1Data[i].data.bab010=grid1.getAt(rowIndex).get('bab010');
		grid1Data[i].data.aac002=(ls_ds2[i]).AAC002;
		grid1Data[i].data.aac003=(ls_ds2[i]).AAC003;
		grid1Data[i].data.aae005=(ls_ds2[i]).AAE005;
		grid1Data[i].data.aae006=(ls_ds2[i]).AAE006;
		grid1Data[i].data.aac012=(ls_ds2[i]).AAC012;
		grid1Data[i].data.bkc124=(ls_ds2[i]).BKC124;
		grid1Data[i].data.bac132=(ls_ds2[i]).BAC132;
		grid1Data[i].data.bae041=grid1.getAt(rowIndex).get('bae041');
		grid1Data[i].data.aac058=(ls_ds2[i]).AAC058;
		
	}
	grid2Store.removeAll();
	grid2Store.add(grid1Data);
	
}

function registerResult(){
	alert("登记成功");
}

