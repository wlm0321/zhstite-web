    
function query(){
	
}

function compute(){
	
}
	function clear(){ 
		odin.reset();
	}

	//////////////////////盘片导入//////////////////////////////
     function  excuteExcel(){
		var gridData=readExcel("6");
 		var adf7Store=Ext.getCmp("adf7").store;
  		var adf7Data=new Array();
  		
        if(gridData!=null){
	  		for(var i=0;i<gridData.length;i++){
	  			adf7Data[i]=new Ext.data.Record({}); 
	            adf7Data[i].data.check=true;
	            adf7Data[i].data.num=gridData[i][0];//序号
	            adf7Data[i].data.aae009=gridData[i][1];//开户名
	            adf7Data[i].data.aae010=gridData[i][2];//银行账号
	            adf7Data[i].data.aae008=gridData[i][3];//开户银行名称
	  			adf7Data[i].data.money=gridData[i][4];//金额
	  			adf7Data[i].data.remark=gridData[i][5];//摘要
	  			
	  		}  		
	  		adf7Store.removeAll();
	  		adf7Store.add(adf7Data); 
        }
        odin.getGridJsonData("adf7"); 
        
	 }
	 
	function save(){
		var adf7Store=Ext.getCmp("adf7").store;
     	if(adf7Store.data.length==0){
  			alert("没有导入入的，请不要点击保存");
  			return false;
  		}
  		odin.getGridJsonData("adf7");
     	odin.submit(document.BatchInputForm,saveSuccess,null);
	}
	
	function saveSuccess(response){
	 	alert("保存成功！");
	 	odin.reset();
	}

