	//过滤街村委会
	function filterEaz076(){
		var eab009 = document.all.eab009.value;
		odin.loadDataForSelectStore('eaz076','EAZ076',eab009,null);
		odin.setSelectValue('eaz076', "");
		odin.setSelectValue('eaz077', "");
	}

	//过滤街路巷
	function filterEaz077(){
		var eaz076 = document.all.eaz076.value;
		if(eaz076 == null){
			alert("请选择街村委会");
		}
		else{
			var aae001 = document.all.aae001.value;
			getEaz077(eaz076, aae001, getEaz077Succ, null, true, true);
		}
	}
	
	function getEaz077Succ(response){
		odin.setSelectValue('eaz077', "");
		odin.reSetSelectData('eaz077',response.data);
		odin.setSelectValue('eaz077', response.data[0].key);
	}
	
	function Print(){
		var eab009 = document.all.eab009_combo.value;
		var eaz076 = document.all.eaz076.value;
		var eaz076_combo = document.all.eaz076_combo.value;
		var eaz077 = document.all.eaz077.value;
		var eaz077_combo = document.all.eaz077_combo.value;
		var aae001= document.all.aae001.value;
		//alert(eab009);
		//alert(eaz076+":"+eaz076_combo);
		//alert(eaz077+":"+eaz077_combo);
		if(confirm("是否打印参保人员登记表？")){
  			odin.billPrint("YW01039016","",
  			"ZQ "+eab009+" ND "+aae001+" CUN "+eaz076+" CUN_s "+eaz076_combo+" LU "+eaz077+" LU_s "+eaz077_combo,true);
  		}
	}

