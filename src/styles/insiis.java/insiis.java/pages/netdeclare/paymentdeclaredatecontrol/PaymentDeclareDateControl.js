/**
 * 基数申报日期控制参数维护
 * @author 周兆巍
 *
 */
    ////////////清屏///////////
	function clear(){
		odin.reset();
	}
	
	
	function save(){
		odin.ext.getCmp('date').stopEditing();				 
      	odin.getGridJsonData("date");  
      	odin.submit(document.paymentDeclareDateControlForm_net,saveSuccess,saveFail);
	}
	function saveSuccess(response){
		odin.alert("保存成功！！！",doOther);
	}
	function doOther(){
		getHistoryDateControlInfo(getHistoryDateControlInfoSuccess,getHistoryDateControlInfoFail,true,true);
	}
	function saveFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	function doOther(){
		odin.reset();
	}
	function saveFail(response){
		odin.showErrorMessage(response);
		odin.reset();		
	}
    function query(){  	
    }	
    function compute(){}	
    
    ////////////////////增加一行/////////////////////////
    function doAdd(){
    	var date=new Date();
    	odin.addGridRowData('date',{aae001:'',eza003:date,eza004:date,aae013:''});  
    } 
    /////////////////////减少一行////////////////////////////////////////
    function doCancel(){
    	var grid=Ext.getCmp('date').store;
		var records = grid.data.length;
		var count = records;
		if(count>=1){
			if(grid.data.itemAt(count-1).get('aae001')!=""||grid.data.itemAt(count-1).get('eza003')!=""||
			grid.data.itemAt(count-1).get('eza004')!=""||grid.data.itemAt(count-1).get('aae013')!=""){
				odin.confirm('是否删除最后一行？',showResult2,'提示');
			}else{
				showResult2("ok");
			}
		}
    }  
    
    showResult2 = function(btn){
		if(btn=="ok"){     
	    	var grid=Ext.getCmp('date').store;
			var records = grid.data.length;
			var count = records;
			grid.remove(grid.data.itemAt(count-1));	
		}         
	}
	
	/////////////////////回调成功/////////////////////
	function getHistoryDateControlInfoSuccess(response){
  		var dateStore=Ext.getCmp("date").store;
  		var dateData=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			dateData[i]=new Ext.data.Record({});
            dateData[i].data.aae001=response.data[i].aae001;	
            dateData[i].data.eza003=odin.Ajax.formatDate(response.data[i].eza003);
            dateData[i].data.eza004=odin.Ajax.formatDate(response.data[i].eza004);
            dateData[i].data.aae013=response.data[i].aae013;
  		}
  		dateStore.removeAll();
  		dateStore.add(dateData);  
	}
	/////////////////////回调失败/////////////////////
	function getHistoryDateControlInfoFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}

