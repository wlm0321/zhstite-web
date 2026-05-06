	function query2( ){

		
		var oiDTO = {};
  		query(oiDTO,query2Success,null); 
	}
	
	function query2Success(response){
		var grid1Store=Ext.getCmp("grid1").store;
  		var grid1Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			grid1Data[i]=new Ext.data.Record({});
  			grid1Data[i].data.aka122=response.data[i].aka122;
  			grid1Data[i].data.ekz020=response.data[i].ekz020;
  			grid1Data[i].data.ekz021=response.data[i].ekz021; 			
  			grid1Data[i].data.aka020=response.data[i].aka020;
  			grid1Data[i].data.aka021=response.data[i].aka021;
  			grid1Data[i].data.aae100=response.data[i].aae100;
  			grid1Data[i].data.ekz019=response.data[i].ekz019; 			
  			grid1Data[i].data.aae013=response.data[i].aae013;
  		}  		
  		grid1Store.removeAll();
  		grid1Store.add(grid1Data);
	}
	
	function getAae140KeyAndValueSuccess(response){
       for(var i=0;i<response.data.length;i++){
	   odin.reSetSelectData('eae020',response.data); 
	   odin.setSelectValue('eae020',response.data[0].value);  
	   }  
    }
	
	function doDbClick(){
		var grid=Ext.getCmp('grid1');
		var record=grid.getSelectionModel().getSelections()[0];
		document.all.aka122.value=record.data.aka122;
		document.all.ekz021.value=record.data.ekz021;
		odin.setSelectValue("ekz020",record.data.ekz020);
		document.all.aka021.value=record.data.aka021;
		document.all.aka020.value=record.data.aka020;
		document.all.ekz019.value=record.data.ekz019;
		odin.setSelectValue("aae100",record.data.aae100);
		document.all.aae013.value=record.data.aae013;
	}
	
	function save1(cxobj){
		 if(MDParam.param1=='1'){
	 	 cxobj.disable();
	 	 return;
	 }
		
		if(document.all.ekz021.value=="")
	  	    {
	  	       alert("病种分类名称不能为空");
	  	       return false;   
	  	    }
	  	if(document.all.ekz020.value=="")
	  	    {
	  	       alert("疾病大类不能为空");
	  	       return false;   
	  	    }
	  	//if(document.all.aae100.value=="")
	  	//    {
	  	//       alert("有效标志不能为空");
	  	//       return false;   
	  	//    }	
		odin.submit(document.DiseaseCategoryMgmtForm,doSuccess,null);		
	}
	
	function doSuccess(){
  		alert("操作完成");
  		query2();
  	}
  	
  	function save2(cxobj){	
  				 if(MDParam.param1=='1'){
	 	 cxobj.disable();
	 	 return;
	 }
		document.all.aka122.value="";
		document.all.ekz021.value="";
		odin.setSelectValue("ekz020","");
		document.all.aka021.value="";
		document.all.aka020.value="";
		document.all.aae013.value="";
		odin.setSelectValue("aae100","1");
		document.all.ekz019.value="";	
	}
	
	
	function getIme1()
    {	
		//<% 
		//	com.insigma.siis.local.util.ImeMnemonicCode list=new com.insigma.siis.local.util.ImeMnemonicCode();   
   		//	list.getImeCOde(%>+document.all.ekz021.value+<%,'1');

		//%>
    	var ekz021;
    	ekz021=document.all.ekz021.value;
    	if(ekz021!=""){ 
			getIme(ekz021,getImeSuccess,null);
		}
    }
    
    function getImeSuccess(response){
        document.all.aka020.value=response.data.aka020;
        document.all.aka021.value=response.data.aka021;		
	}
	
	function check()
    {	
		if(document.all.ekz021.value=="")
	   	{
	      alert("请先输入病种分类名称");
	      odin.setSelectValue("ekz020","");
	      return false;   
	    }	
    }

