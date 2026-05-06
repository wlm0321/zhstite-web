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
		if(eaz076 == null || eaz076 == ""){
			//alert("请选择街村委会");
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
		var eab009 = document.all.eab009.value;
		var eaz076 = document.all.eaz076.value;
		var eaz077 = document.all.eaz077.value;
		var aae001= document.all.aae001.value;
		//if(eaz076 == "" || eaz076 == ""){	//如果不选择村居委会,查选出该镇街下的全部村居委会再全部打印
		//	 getEaz076(eab009,getEaz076Succ,null,true,true);
		//}
		//else{
			if(eaz077 == "" || eaz077 == ""){
				alert("请输入街路巷");
				return false;
			}
			//if(confirm("是否打印抄告单？")){
  				odin.billPrint("YW01010020","","ND "+aae001+" CUN "+eaz076+" LU "+eaz077,true);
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
		if(num < length){	//查询出该村居委会下的街路巷,并打印抄告单
			//alert(cun[num]);
			getEaz077(cun[num], getSucc, null, true, true);
		}
		
	}
	
	function getSucc(response){
		var aae001= document.all.aae001.value;
		for(var i = 0; i < response.data.length; i++){	//打印抄告单
			//alert(cun[num] + "--" + response.data[i].key);
			odin.billPrint("YW01010020","","ND "+aae001+" CUN "+cun[num]+" LU "+response.data[i].key,true);
		}
		print();	//打印下一个村
	}

