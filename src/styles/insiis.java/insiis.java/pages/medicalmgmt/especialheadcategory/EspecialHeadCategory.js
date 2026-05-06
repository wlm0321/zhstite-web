	function query2(){
		odin.ext.getCmp('grid1').store.removeAll();
		var ehDTO = {};
  		query(ehDTO,query2Success,null); 
	}
	
	function query2Success(response){
		var grid1Store=Ext.getCmp("grid1").store;
  		var grid1Data=new Array(response.data.queryList.length);
  		for(var i=0;i<response.data.queryList.length;i++){
  			grid1Data[i]=new Ext.data.Record({});
  			grid1Data[i].data.aaa102=response.data.queryList[i].aaa102;
  			grid1Data[i].data.aaa103=response.data.queryList[i].aaa103;
  			grid1Data[i].data.aae100=response.data.queryList[i].aae100; 			
  			grid1Data[i].data.aaz093=response.data.queryList[i].aaz093;
  		}  		
  		grid1Store.removeAll();
  		grid1Store.add(grid1Data);
	}
	
	function doDbClick(){
		var grid=Ext.getCmp('grid1');
		var record=grid.getSelectionModel().getSelections()[0];
		document.all.aaa102.value=record.data.aaa102;
		document.all.aaa103.value=record.data.aaa103;
		odin.setSelectValue("aae100",record.data.aae100);
		document.all.aaz093.value=record.data.aaz093;
	}
	
	function save1(){
	  	if(document.all.aaa103.value=="")
	  	    {
	  	       alert("类别名称不能为空");
	  	       return false;   
	  	    }
	  	if(document.all.aae100.value=="")
	  	    {
	  	       alert("有效标志不能为空");
	  	       return false;   
	  	    }	
		odin.submit(document.all.ehcForm,doSuccess,null); 	
	}
function add(){
	document.all.aaa102.value="";
	document.all.aaa103.value="";
	odin.setSelectValue("aae100","");
	document.all.aaz093.value="";
	}
function doSuccess(){
	alert("操作成功!");
	document.all.aaa102.value="";
	document.all.aaa103.value="";
	odin.setSelectValue("aae100","");
	document.all.aaz093.value="";
	query2();
	}
function clear(){}
function save(){
	save1();
	}

