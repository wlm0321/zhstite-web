	function getPersonInfo(response){
		var aac001 = response.aac001;
		document.all.aac001.value = aac001;
		getPersonCivilInfo(aac001,getPersonCivilInfoSuccess,null);
	}
	function getPersonCivilInfoSuccess(response){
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
  			ab02Data[i].data.aae100=response.data[i].aae100;
  			ab02Data[i].data.akc021=response.data[i].akc021;
  			ab02Data[i].data.eae020=response.data[i].eae020;
  		}  		
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data);
	}
	function clear(){
		odin.reset();
	}
	function filter(e){
		var record = e.record;		
        var field = e.field;
        alert(field);
        var grid = e.grid; 
        var originalValue = e.originalValue;
        var value = e.value;
        var row = e.row;
        var column = e.column;
        var cancel = e.cancel;
        var rowData = grid.store.getAt(row);
        if(field=="eae020"){
        	alert("111111111");
        }
	}
    function save(){
		odin.ext.getCmp('grid1').stopEditing();
        odin.getGridJsonData("grid1");   
		odin.submit(document.civilInfoAlterForm,saveSuccess,null)
   }
	function saveSuccess(response){
		odin.alert("保存成功",doOther);
	}
	function doOther(){
		odin.reset();
	}

