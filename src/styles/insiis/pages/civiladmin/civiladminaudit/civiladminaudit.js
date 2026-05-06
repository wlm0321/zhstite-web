	function checkRetrieAdminAudit(response)
	{	
		var aac001;
		aac001=response.aac001;
		document.all.aac001.value=aac001;
	}
    function query(){
    	var aac001 = document.all.aac001.value;
    	var aae030 = document.all.aae030.value;
    	var aae100 = document.all.aae100.value;
    	getinfoforaudit(aac001,aae030,aae100,getinfoforauditSuccess,null);
    }
    function getinfoforauditSuccess(response){
    	var ab02Store=Ext.getCmp("grid1").store;
	    var ab02Data=new Array(response.data.length);
  	    for(var i=0;i<response.data.length;i++){
  			ab02Data[i]=new Ext.data.Record({});
  			ab02Data[i].data.check=false;
  			ab02Data[i].data.ekz004=response.data[i].ekz004;
  			ab02Data[i].data.aac001=response.data[i].aac001;
  		  	ab02Data[i].data.aae135=response.data[i].aae135;
  			ab02Data[i].data.aac003=response.data[i].aac003;
  			ab02Data[i].data.aae030=response.data[i].aae030;
  			document.all.aac001.value=response.data[i].aac001;
  			ab02Data[i].data.aae100=response.data[i].aae100;
  			ab02Data[i].data.akc021=response.data[i].akc021;
  			ab02Data[i].data.eae020=response.data[i].eae020;
  			ab02Data[i].data.aae036=odin.Ajax.formatDate(response.data[i].aae036);
  		}  		
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data);
    }
    function clear(){
    	odin.reset();
    }
	function save(){
		odin.ext.getCmp('grid1').stopEditing();
        odin.getGridJsonData("grid1");   
		odin.submit(document.civilAdminAuditForm,saveSuccess,null);
	}
	function saveSuccess(){
		odin.alert("审核成功!",doOther);
	}
	function doOther(){
		odin.reset();
	}
		

