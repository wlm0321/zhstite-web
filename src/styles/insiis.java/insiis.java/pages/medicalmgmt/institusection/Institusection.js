	function query2(){
		var oiDTO = {};
  		query(oiDTO,query2Success,null); 
	}
	
	function query3(){
		odin.ext.getCmp('grid1').store.removeAll();
		var oiDTO = {};
		oiDTO.sakf002=document.all.sakf002.value;
  		queryInfo(oiDTO,query2Success,null); 
	}
	
	function query2Success(response){
		var grid1Store=Ext.getCmp("grid1").store;
  		var grid1Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			grid1Data[i]=new Ext.data.Record({});
  			grid1Data[i].data.akf001=response.data[i].akf001;
  			grid1Data[i].data.akf002=response.data[i].akf002;
  			grid1Data[i].data.ekf003=response.data[i].ekf003;
  			grid1Data[i].data.aka020=response.data[i].aka020;	
  			grid1Data[i].data.aka021=response.data[i].aka021;
  			grid1Data[i].data.aae100=response.data[i].aae100;
  		}  		
  		grid1Store.removeAll();
  		grid1Store.add(grid1Data);
	}
	
	function getInfo(){
		var ekz021;
    	ekz021=document.all.akf002.value;
    	if(ekz021!=""){ 
			getIme(ekz021,getImeSuccess,null);
		}
	}
	
	function getImeSuccess(response){
        document.all.aka020.value=response.data.aka020;
        document.all.aka021.value=response.data.aka021;		
	}
	
	function doDbClick(){
		var grid=Ext.getCmp('grid1');
		var record=grid.getSelectionModel().getSelections()[0];
		document.all.akf001.value=record.data.akf001;
		document.all.akf002.value=record.data.akf002;
		//odin.setSelectValue("ekf003",record.data.ekf003);
		document.all.ekf003.value=record.data.ekf003;
		document.all.aka020.value=record.data.aka020;
		document.all.aka021.value=record.data.aka021;
		odin.setSelectValue("aae100",record.data.aae100);
	}
	
	function save1(){	
		if(document.all.akf002.value=="")
	  	    {
	  	       alert("科室名称不能为空");
	  	       return false;   
	  	    }
	  	if(document.all.aae100.value=="")
	  	    {
	  	       alert("有效标志不能为空");
	  	       return false;   
	  	    }
		odin.submit(document.InstitusectionForm,doSuccess,null); 		
	}
	
	function doSuccess(){
  		alert("操作完成");
  		odin.reset();
  		query2();
  	}
  	
  	function save2(){	
		document.all.akf001.value="";
		document.all.akf002.value="";
		document.all.ekf003.value="2";
		//odin.setSelectValue("ekf003","");
		document.all.aka020.value="";
		document.all.aka021.value="";
		odin.setSelectValue("aae100","1");		
	}
	
	function check()
    {	
		if(document.all.akf002.value=="")
	   	{
	      alert("请先输入科室名称");
	      odin.setSelectValue("aae100","");
	      return false;   
	    }	
    }

