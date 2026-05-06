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
		//odin.setSelectValue('eaz077', "");
		odin.reSetSelectData('eaz077',response.data);
		//odin.setSelectValue('eaz077', response.data[0].key);
	}
	
	function Print(){
		var eab009 = document.all.eab009.value;
		var eab009_combo = document.all.eab009_combo.value;
		var eaz076 = document.all.eaz076.value;
		var eaz076_combo = document.all.eaz076_combo.value;
		var eaz077 = document.all.eaz077.value;
		var eaz077_combo = document.all.eaz077_combo.value;
		var aae001= document.all.aae001.value;
		//alert(eab009);
		//alert(eaz076+":"+eaz076_combo);
		//alert(eaz077+":"+eaz077_combo);
		//if(eaz076 == "" || eaz076 == ""){	//如果不选择村居委会,查选出该镇街下的全部村居委会再全部打印
		//	 getEaz076(eab009,getEaz076Succ,null,true,true);
		//}
		//else{
			if(eaz077 == null || eaz077 == ""){
				alert("请输入街路巷");
				return false;
			}
			//if(confirm("是否打印参保人员登记表？")){
  				odin.billPrint("YW01039003","",
  				"ZQ "+eab009_combo+" ND "+aae001+" CUN "+eaz076+" CUN_s "+eaz076_combo+" LU "+eaz077+" LU_s "+eaz077_combo,true);
  			//}
		//}
		
	}
	
	var cun; //定义一维数组
	var num = -1;
	var length;
	function getEaz076Succ(response){
		cun = response.data;
		length = response.data.length;
		print();
	}
	
	function print(){
		num++;	//下一个村
		odin.setSelectValue('eaz076',cun[num]);
		if(num < length){	//查询出该村居委会下的街路巷,并打印参保人员登记表
			//alert(cun[num]);
			getEaz077(cun[num], getSucc, null, true, true);
		}
		
	}
	
	function getSucc(response){
		var aae001= document.all.aae001.value;
		var eab009_combo = document.all.eab009_combo.value;
		var eaz076 = document.all.eaz076.value;
		var eaz076_combo = document.all.eaz076_combo.value;
		odin.reSetSelectData('eaz077',response.data);
		/*
		for(var i = 0; i < response.data.length; i++){	//打印参保人员登记表
			odin.setSelectValue('eaz077',response.data[i].key);
			alert(document.all.eaz077_combo.value);
		}*/
		for(var i = 0; i < response.data.length; i++){	//打印参保人员登记表
			odin.setSelectValue('eaz077',response.data[i].key);
			var eaz077 = document.all.eaz077.value;
			var eaz077_combo = document.all.eaz077_combo.value;
			//alert(eab009_combo+"  "+eaz076+"  "+eaz076_combo+"   "+eaz077+"  "+eaz077_combo );
			odin.billPrint("YW01030003","",
  				"ZQ "+eab009_combo+" ND "+aae001+" CUN "+eaz076+" CUN_s "+eaz076_combo+" LU "+eaz077+" LU_s "+eaz077_combo,true);
		}
		print();	//打印下一个村
	}

