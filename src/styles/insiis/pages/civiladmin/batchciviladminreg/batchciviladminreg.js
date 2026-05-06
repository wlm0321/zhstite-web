/**
 * 缴费基数的批量导入
 * @author 周兆巍
 *
 */
 
     //////////////////桌面清屏/////////////////
	 function clear()
	 {
       	odin.reset();	
	 } 
	 function showgridinfo(){
	 	var gridData=readExcel("6");
	 	var grid1Data = new Array();
 		var ac01Store=Ext.getCmp("personinfo").store;
        if(gridData!=null){
	  		for(var i=1;i<gridData.length;i++){
	  			grid1Data[i-1]=new Ext.data.Record({}); 
	            grid1Data[i-1].data.check=true;
		        grid1Data[i-1].data.aac003=gridData[i][0];//姓名
				grid1Data[i-1].data.aae135=gridData[i][1];//身份证
				grid1Data[i-1].data.akc021=gridData[i][2];//人员类别
				grid1Data[i-1].data.eae020=gridData[i][3];//待遇险种类别	
				grid1Data[i-1].data.aae030=gridData[i][4];//开始日期	
				grid1Data[i-1].data.aae031=gridData[i][5];//结束日期	
	  		}  		
	  		ac01Store.removeAll();
	  		ac01Store.add(grid1Data); 
        }
	 }
     //////////////////////盘片导入//////////////////////////////
     function  excuteExcel()
	 {  
		var a=odin.getGridJsonData("personinfo");
		saveExcelToKl61(a,saveExcelToKl61Success,null);
	 }
	function saveExcelToKl61Success(response){
		odin.alert("导盘成功!请勿忘点击保存");
	}
	 ///////////////////////保存////////////////////////////     
	 function save(){
	 	saveInfoToKc61(saveInfoToKc61Success,null);
	 }
	 function saveInfoToKc61Success(response){
	 	odin.alert("保存成功",doOther);
	 }
	 function saveFail(response){
	 	odin.showErrorMessage(response);
	 	odin.reset();
	 }
	 function doOther(){
	 	odin.reset();
	 }

