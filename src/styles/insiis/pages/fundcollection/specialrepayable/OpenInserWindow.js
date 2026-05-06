	
	function afterChange(e){
			var grid = e.grid;
	     	var value = e.value;
	     	var row = e.row;
	     	var column = e.column;
	     	var rowData = grid.store.getAt(row);
	     	for(var i=0;i<row+1;i++){
	     		var aae021 = rowData.get("aae021");
	     		var aae023 = rowData.get("aae023");
	     		var aae025 = rowData.get("aae025");
	     		var aae027 = rowData.get("aae027");
	     		var aae029 = rowData.get("aae029");
	     		if(aae021==0){
	     			aae021 = "";
	     		}
	     		if(aae023==0){
	     			aae023 = "";
	     		}
	     		if(aae025==0){
	     			aae025 = "";
	     		}
	     		if(aae027==0){
	     			aae027 = "";
	     		}
	     		if(aae029==0){
	     			aae029 = "";
	     		}
	     		var allsum = odin.round(aae021-(- aae023)-(-aae025)-(-aae027)-(-aae029),2);
	     		rowData.set("allsum",allsum);
	     	}
	}
	
//	 function getEaa010(){
//		var aic020 = document.all.aic020.value;
//		var a1 = document.all.a1.value;
//		document.all.eaa010.value = aic020*a1/100;
//	}
//	
//	function getEaa007(){
//		var aic020 = document.all.aic020.value;
//		var a2 = document.all.a2.value;
//		document.all.eaa007.value = aic020*a2/100;
//	}
//	function getEaa043(){
//		var aic020 = document.all.aic020.value;
//		var a3 = document.all.a3.value;
//		document.all.eaa043.value = aic020*a3/100;
//	}
//	function getEaa042(){
//		var aic020 = document.all.aic020.value;
//		var a4 = document.all.a4.value;
//		document.all.eaa042.value = aic020*a4/100;
//	}
//		

