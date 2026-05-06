    
function query(){
	
}

function compute(){
	
}
	function clear(){ 
		odin.reset();
	}

	//////////////////////盘片导入//////////////////////////////
     function  excuteExcel(){
		var gridData=readExcel("4");
 		var adf7Store=Ext.getCmp("adf7").store;
  		var adf7Data=new Array();
  		alert('adf7');
        if(gridData!=null){
	  		for(var i=0;i<gridData.length;i++){
	  			adf7Data[i]=new Ext.data.Record({}); 
	            adf7Data[i].data.check=true;
	            adf7Data[i].data.num=gridData[i][0];//序号
	            adf7Data[i].data.aab001=gridData[i][1];//编码
	  			adf7Data[i].data.type=gridData[i][2];//类型
	  			adf7Data[i].data.money=gridData[i][3];//金额
	  			
	  		}  		
	  		adf7Store.removeAll();
	  		adf7Store.add(adf7Data); 
        }
        odin.getGridJsonData("adf7"); 
        
	 }
	 
	function save(){
		var adf7Store=Ext.getCmp("adf7").store;
     	if(adf7Store.data.length==0){
  			alert("没有录入的人，请不要点击保存");
  			return false;
  		}
  		odin.getGridJsonData("adf7");
     	odin.submit(document.Adf7InputForm,saveSuccess,null);
	}
	
	function saveSuccess(response){
	 	alert("保存成功！");
	 	odin.reset();
	}

