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
  			grid1Data[i].data.aaz149=response.data.queryList[i].aaz149;
  			grid1Data[i].data.aka035=response.data.queryList[i].aka035;
  			grid1Data[i].data.eke070=response.data.queryList[i].eke070; 			
  			grid1Data[i].data.eke071=response.data.queryList[i].eke071;
  			grid1Data[i].data.aka020=response.data.queryList[i].aka020;
  			grid1Data[i].data.aka021=response.data.queryList[i].aka021; 			
  			grid1Data[i].data.aae100=response.data.queryList[i].aae100;
  			grid1Data[i].data.aae013=response.data.queryList[i].aae013;
  			grid1Data[i].data.gah001=response.data.queryList[i].gah001;
  		}  		
  		grid1Store.removeAll();
  		grid1Store.add(grid1Data);
	}
	
	function doDbClick(){
		var grid=Ext.getCmp('grid1');
		var record=grid.getSelectionModel().getSelections()[0];
		document.all.aaz149.value=record.data.aaz149;
		document.all.aka035.value=record.data.aka035;
		odin.setSelectValue("eke071",record.data.eke071);
		document.all.eke070.value=record.data.eke070;
		document.all.aka020.value=record.data.aka020;
		document.all.aka021.value=record.data.aka021;
		odin.setSelectValue("aae100",record.data.aae100);
		document.all.aae013.value=record.data.aae013;
		document.all.gah001.value=record.data.gah001;
	}
	function save1(){
	  	if(document.all.aka035.value=="")
	  	    {
	  	       alert("特殊病种编码不能为空");
	  	       return false;   
	  	    }
	  	if(document.all.eke070.value=="")
	  	    {
	  	       alert("特殊病种名称不能为空");
	  	       return false;   
	  	    } 	
	  	if(document.all.eke071.value=="")
	  	    {
	  	       alert("特殊病种类别不能为空");
	  	       return false;   
	  	    }
	  	if(document.all.aka020.value=="")
	  	    {
	  	       alert("拼音玛不能为空");
	  	       return false;   
	  	    }
	    if(document.all.aka021.value=="")
	  	    {
	  	       alert("五笔玛不能为空");
	  	       return false;   
	  	    }
	    if(document.all.aae100.value=="")
	  	    {
	  	       alert("有效标志不能为空");
	  	       return false;   
	  	    }
		odin.submit(document.all.edmForm,doSuccess,null); 	
	}
function add(){
	document.all.aka035.value="";
	document.all.eke070.value="";
	odin.setSelectValue("eke071","");
	document.all.aka020.value="";
	document.all.aka021.value="";
	odin.setSelectValue("aae100","");
	document.all.aae013.value="";
	document.all.aaz149.value="";
	document.all.gah001.value="";
	}
function doSuccess(){
	alert("操作成功!");
	document.all.aka035.value="";
	document.all.eke070.value="";
	odin.setSelectValue("eke071","");
	document.all.aka020.value="";
	document.all.aka021.value="";
	odin.setSelectValue("aae100","");
	document.all.aae013.value="";
	document.all.aaz149.value="";
	document.all.gah001.value="";
	query2();
	}
function clear(){}
function compute(){}
function save(){
	save1();
	}
function getIme1(){
   	var ekz021;
   	ekz021=document.all.eke070.value;
   	if(ekz021!=""){ 
		getIme(ekz021,getImeSuccess,null,false,false);
	}
}
function getImeSuccess(response){
    document.all.aka020.value=response.data.aka020;
    document.all.aka021.value=response.data.aka021;		
}

