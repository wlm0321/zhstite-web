	//清屏
	function doreset(){
		odin.reset();
	}
	
	//盘片导入
	function excuteExcel(){
		var gridData = readExcel("5");
 		var ac06Store = Ext.getCmp("ac06").store;
  		var ac06Data = new Array();
        if(gridData != null){
	  		for(var i = 1; i < gridData.length; i++){
	  			ac06Data[i-1] = new Ext.data.Record({}); 
	  			ac06Data[i-1].data.aae135 = gridData[i][0];	//身份证
	  			ac06Data[i-1].data.aac003 = gridData[i][1];	//姓名
	  			//ac06Data[i-1].data.aac004 = gridData[i][2];	//性别
	  			//ac06Data[i-1].data.aac005 = gridData[i][3];	//民族
	  			//ac06Data[i-1].data.aac006 = formatJsDate(gridData[i][4]);	//出生日期
	  		}
	  		ac06Store.removeAll();
	  		ac06Store.add(ac06Data); 
        }
	}
	
	//核对
	function Check(){
		var grid = odin.getGridJsonData('ac06');
		check(grid, checkSucc, null);
	}
	
	function checkSucc(resopnse){
		var ac06data = Ext.getCmp('ac06').store.data;
		var ac06Store = Ext.getCmp('ac06').store;
		var ac06Data = new Array(ac06data.length);
		for(var i = 0; i < ac06data.length; i++){
  			ac06Data[i] = new Ext.data.Record({}); 
  			ac06Data[i].data.aae135 = ac06data.itemAt(i).get('aae135');	//身份证
  			ac06Data[i].data.aac003 = ac06data.itemAt(i).get('aac003');	//姓名
  			//ac06Data[i].data.aac004 = ac06data.itemAt(i).get('aac004');	//性别
  			//ac06Data[i].data.aac005 = ac06data.itemAt(i).get('aac005');	//民族
  			//ac06Data[i].data.aac006 = formatJsDate(gridData[i][4]);	//出生日期
  			ac06Data[i].data.check = resopnse.data[i];
	  	}
	  	ac06Store.removeAll();
	  	ac06Store.add(ac06Data);
	}
	
	function Save(){}

