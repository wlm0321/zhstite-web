var canSave = false;

function query(){
	
}
function clear(){
	odin.reset();
}

function compute(){
	
}

function save(){
	
}

function daochu1(){
	expExcel("grid1");
}
function daochu2(){
	expExcel("grid2");
}

 //////////////////////盘片导入//////////////////////////////
     function  excuteExcel(){	
     
		var gridData=readExcel("3");
 		var grid1Store=Ext.getCmp("grid1").store;
  		var grid1Data=new Array();
        if(gridData!=null){
	  		for(var i=0;i<gridData.length;i++){
	  			grid1Data[i]=new Ext.data.Record({}); 
                grid1Data[i].data.aac003=gridData[i][0].replace(/\s|\-/g, "");//姓名
	           	grid1Data[i].data.aae135=gridData[i][1].replace(/\s|\-/g, "");//身份证
	           	grid1Data[i].data.eac001=gridData[i][2];
	  		}  		
	  		grid1Store.removeAll();
	  		grid1Store.add(grid1Data); 
        }
        var grid1Json = odin.getGridJsonData("grid1"); 
        contrastInfo(grid1Json,checkPersonBatchInsureSuccess,null);  
	 }
	 
	 
function checkPersonBatchInsureSuccess(response){
	var grid1Store=Ext.getCmp("grid1").store;
	var grid2Store=Ext.getCmp("grid2").store;
	
	    var grid1Data=new Array();
	    var grid2Data=new Array();
	    var j=0;
	    var k=0;
  	    for(var i=0;i<response.data.length;i++){
  	    	if(response.data[i].temp == "0"){
  	    		grid1Data[j]=new Ext.data.Record({});
  	    		grid1Data[j].data.aac003=response.data[i].aac003;
		    	grid1Data[j].data.aae135=response.data[i].aae135;
		   	 	grid1Data[j].data.eac001=response.data[i].eac001;
  	    	}else{
  	    		grid2Data[k]=new Ext.data.Record({});
  	    		grid2Data[k].data.aac003=response.data[i].aac003;
		    	grid2Data[k].data.aae135=response.data[i].aae135;
		    	grid2Data[k].data.eac001=response.data[i].eac001;
		    	grid2Data[k].data.cw=response.data[i].cw;
  	    	}
  	    	
  		}  		
  		grid1Store.removeAll();
  		grid1Store.add(grid1Data);
  		grid2Store.removeAll();
  		grid2Store.add(grid2Data);
 
}













	

