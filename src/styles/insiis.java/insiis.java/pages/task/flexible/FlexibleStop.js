 function query(){
	
	var projid = "";

	flexibleQuery(projid,projidQueryResult,null);

}
//根据统一办件编码查询
function projidlQueryResult(response){
	document.all.aab301.value = response.data.aab301;
	document.all.bab010.value = response.data.bab010;
	odin.setSelectValue("bac133",response.data.bac133);
	odin.setSelectValue("bac134",response.data.bac134);
	odin.setSelectValue("bac161",response.data.bac161);
	document.all.bae040.value = response.data.bae040;
	document.all.bae041.value = response.data.bae041;
	document.all.bae042.value = response.data.bae042;
	odin.setSelectValue("bke330",response.data.bke330);
	document.all.aac002.value = response.data.aac002;
	document.all.aac003.value = response.data.aac003;
	document.all.aac058.value = response.data.aac058;
	document.all.aae005.value = response.data.aae005;
	 
} 
//打开页面自动查询  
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
	    grid1Data[i].data.aac058=(response.data[i]).aac058;
	    grid1Data[i].data.aae005=(response.data[i]).aae005;
	    grid1Data[i].data.aab301=(response.data[i]).aab301;
	    grid1Data[i].data.bab010=(response.data[i]).bab010;
	    grid1Data[i].data.bac133=(response.data[i]).bac133;
	    grid1Data[i].data.bac134=(response.data[i]).bac134;
	    grid1Data[i].data.bae040=(response.data[i]).bae040;
	    grid1Data[i].data.bae041=(response.data[i]).bae041;
	    grid1Data[i].data.bac130=(response.data[i]).bac130;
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
  grid1Store.add(grid1Data);
  
}
//双击事件
function paddingData(grid,rowIndex,event){
  
  var grid1 = Ext.getCmp('grid1').store;
  
  document.all.projid.value = grid1.getAt(rowIndex).get('projid');
  document.all.aab301.value = grid1.getAt(rowIndex).get('aab301');
  document.all.bab010.value = grid1.getAt(rowIndex).get('bab010');
  odin.setSelectValue("bac133",grid1.getAt(rowIndex).get('bac133'));
  odin.setSelectValue("bac134",grid1.getAt(rowIndex).get('bac134'));
  document.all.bae040.value = grid1.getAt(rowIndex).get('bae040');
  document.all.bae041.value = grid1.getAt(rowIndex).get('bae041');
  document.all.aac002.value = grid1.getAt(rowIndex).get('aac002');
  document.all.aac003.value = grid1.getAt(rowIndex).get('aac003');
  document.all.aac058.value = grid1.getAt(rowIndex).get('aac058');
  document.all.aae005.value = grid1.getAt(rowIndex).get('aae005');
  
}
function cancellation(){
	document.all.bjjg.value = "09";
	odin.submit(document.all.FlexibleStopForm,saveSuccess,null)
}
function register(){
	document.all.bjjg.value = "10";
	odin.submit(document.all.FlexibleStopForm,saveSuccess,null);
}

function saveSuccess(response){
  		alert('保存成功');
  			
}

   



