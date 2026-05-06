
function onQuery(){
	var eke054 = document.all.eke054.value;
	var eac001 = document.all.eac001.value;
	var systime = SysParam.sysdate.format('Y');
	if(eke054==null||eke054==""){
		alert("请输入年度！");
	}else if(eke054 > systime){
		alert("年份不能超过本年度！");
	}else{
		
			var   eke084=document.all.eke084.value;
		var medDTO={};
		medDTO.eke084=document.all.eke084.value;
			medDTO.eke054=document.all.eke054.value;
			medDTO.eac001 = document.all.eac001.value;
		queryByRetire(medDTO,querySuccess,failfun,null,null);
	}
}

function querySuccess(response){
     var sum = 0;
    var summ = 0;
    var count = 0;
	var grid1Store=Ext.getCmp("grid1").store;
	var grid1Data=new Array(response.data.length);
	for(var i=0;i<response.data.length;i++){
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.check=false;
		grid1Data[i].data.eac001=(response.data[i])[0];
		grid1Data[i].data.aac003=(response.data[i])[1];
		grid1Data[i].data.aab004=(response.data[i])[2];
		grid1Data[i].data.akc021=(response.data[i])[3];
		grid1Data[i].data.eke083=(response.data[i])[4];
		grid1Data[i].data.eke084=(response.data[i])[5];
		grid1Data[i].data.aaz308=(response.data[i])[6];
		grid1Data[i].data.eaz002=(response.data[i])[7];
	    grid1Data[i].data.aae044=(response.data[i])[8] ;
	    grid1Data[i].data.aab0041=(response.data[i])[9] ;
		sum = grid1Data[i].data.eke083;
		summ += sum;
		count = response.data.length;
	} 
	document.all.sum.value = summ +" 元";
	document.all.count.value = count + " 人";		
	grid1Store.removeAll();
	grid1Store.add(grid1Data);
}
function doChange(e){
	var grid = e.grid;
    var value = e.value;
    var row = e.row;
    var column = e.column;
    var rowData = grid.store.getAt(row);
    rowData.set('check','1');
    //e.cancel = true;
}
function failfun(){
	
}
function onSave(){
	var store = odin.ext.getCmp('grid1').store;
  	var isCheck = false;
  	for(i=0;i<store.getCount();i++){
  	    var rs = store.getAt(i);     
  	    if(rs.get('check')==true){
  	       isCheck = true;
  	    }
  	}
  	if(isCheck==false){
  		alert("请选择数据");
  	}else{  	
	  	odin.getGridJsonData("grid1");
		odin.submit(document.RetiredFeeReleaseCalForm,saveSuccess,null);
  	}
}

function saveSuccess(){
	alert("保存成功");
	onQuery();
}



