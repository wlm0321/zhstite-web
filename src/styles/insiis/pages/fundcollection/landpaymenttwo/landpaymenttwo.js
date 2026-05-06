	var birth=0;
	var today=0;
	var aac001;
	//清空操作
	function reset(){
		odin.reset();
	}

	function query(){
		search();
	}
	function clear(){
		reset();
	}
	function compute(){
	}
	
	//获取个人信息
	function findPersonInfo(response){
    	 aac001 = response.aac001;
    	 document.all.aac001.value=aac001;
    	 document.all.eac001.value=response.eac001;
    	 document.all.aae135.value=response.aae135;
    	 document.all.aac003.value=response.aac003;
    	 document.all.aab001.value='997236';
    	 document.all.aaz001.value='47538';
    	 document.all.aab004.value='农婚知青折算人员';
    	 load(aac001,loadSucc,null);
    	 getUnits();
	}
	
	
	


	function loadSucc(response){
		document.all.sj2.value = response.data;
	}
	
	function getUnits(){
		var aac001 = document.all.aac001.value;
		var aaz001 = document.all.aaz001.value;
		var aab001 = document.all.aab001.value;
		if(aac001==null||aac001==''){
			alert('请输入人员！')
			return false;
		}
		if(aaz001==null||aaz001==''){
			alert('请输入单位！')
			return false;
		}
		
		if(aab001!="997236"){
			alert("请输入名为农婚知青折算人员的单位");
			return false;
		}
		
		
		var sql=" select a.aac001,a.aae002,b.aab001,c.aab004,a.aic020,a.aae023,a.aae058 from ac43 a,ab01 b,ae10 c where a.aaz001=b.aaz001 and a.aaz001=c.aaz001 and a.aac001="+aac001+" and a.aaz001="+aaz001+" and a.aae003>=200611 and a.aae003 <=201108 and a.aae140='10'" ;
//	 odin.alert(sql);
	 	var params = {};
	 	params.querySQL = sql;
	 	params.sqlType = "SQL";
	 	odin.loadPageGridWithQueryParams('grid1', params);
		
		
		
	}
	
	
	//保存补缴申请
	function save(){
		var aac001 = document.all.aac001.value;
		var aaz001 = document.all.aaz001.value;
		var aab001 = document.all.aab001.value;
		var sj2 = document.all.sj2.value;
		if(aac001==null||aac001==''){
			alert('请输入人员！')
			return false;
		}
		if(aaz001==null||aaz001==''){
			alert('请输入单位！')
			return false;
		}
		if(sj2==null||sj2==''){
			alert('请输入下乡劳动开始时间')
			return false;
		}
		
		if(aab001!="997236"){
			alert("请输入名为农婚知青折算人员的单位");
			return false;
		}
		
		//var sj = sj2.substr(0,4)+sj2.substr(5,2);
		document.all.sj.value = sj2;
//		alert(aac001);
//		alert(aaz001);
//		alert(sj);
		
		odin.submit(landpaymenttwoform, saveSuccess, null);
	}
		
	//保存成功
	function saveSuccess(rm){
		//alert(sno);
    	alert("保存成功");
    	clear();
	}

