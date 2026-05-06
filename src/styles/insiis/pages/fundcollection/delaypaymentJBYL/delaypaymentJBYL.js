	var flag=false;
	function clear(){
       	odin.reset();
	 }
	 
	
	function getPerInfo(response){
		var aac001=response.aac001;
		var eac001=response.eac001;
		var aac003=response.aac003;
		var aae135=response.aae135;
		var aac004=response.aac004;
		document.all.aac004.value = aac004;
		document.all.aac001.value = aac001;
		document.all.eac001.value = eac001;
		document.all.aac003.value = aac003;
		if(aac004=='1'){
			//document.all.month.value = 300;
			document.all.month.value = 240;
		}
		else if(aac004=='2'){
			var myDate = new Date();
		    var tYear = myDate.getFullYear();
		    document.all.month.value = 240;
		    //tYear = '2021';
		    //if(tYear < 2020){
		    //	document.all.month.value = 240;
		    //}else if(tYear == 2020){
		    //	document.all.month.value = 252;
		    //}else if(tYear == 2021){
		    //    document.all.month.value = 264;
		    //}else if(tYear == 2022){
		    //    document.all.month.value = 276;
		    //}else if(tYear == 2023){
		    //    document.all.month.value = 288;
		    //}else if(tYear >= 2024){
		    //    document.all.month.value = 300;
		    //}
		}
		getAaz001JBYLAac001(aac001,getaaz001suss,null);
		getOrg(aac001,getOrgSuccess,null);
		cheakyibao(aac001,cheakyibaoSucc,null);
		checkzt(aac001,checkztsuss,checkztfail);
		
	 }
	 function checkztsuss(response){
	 	if(response.data){
		alert(response.data);
		}
	 }
	 function checkztfail(response){
	  alert("失败");
	 }
	 function cheakyibaoSucc(response){
		if(response.data){
		alert(response.data);
		}
	}	
	 function getOrgSuccess(response){
		var aac001 = document.all.aac001.value;
		getMedicareMonth(aac001,getMonthSucc,null);
		gettxsj(aac001,gettxsjSucc,null);
	}
	
	function getMonthSucc(response){
	var eac003=0;
			for(var i=0;i<response.data.length;i++)
			{
				
				if(response.data[i].aac155=='EKC002')
				{	eac003=response.data[i].aac156;
					document.all.EKC002.value=response.data[i].aac156;
				}
				if(response.data[i].aac155=='AIC162')
				{	
					document.all.aae030.value=Date.addMonthYM(response.data[i].aac156,1);;
					document.all.AIC162.value=response.data[i].aac156;
				}
				
			}
			var n=document.all.month.value-eac003;
	document.all.aic003.value=document.all.month.value-eac003; 
	//document.all.aic005.value=Date.addMonthYM(SysParam.opym,document.all.aic003.value);
	//alert(n.length);
	
	//var year=Math.floor(document.all.aae030.value/100);
	//var month=document.all.aae030.value%100-1;
	//var d=new Date(year,month,1);
	//d.setMonth(d.getMonth()+n);
	//var year1=d.getYear();
	//var month1=d.getMonth()+1;
	  document.all.aic005.value=Date.addMonthYM(document.all.AIC162.value,n+1);
	//document.all.aic005.value= year1*100+month1;
    }
    
    var num=1,check=false;
	function clickdq(){
	   num++;
	   var n=document.all.aic003.value;
	   if(num%2==0){
	   	  check=true;
	   	  document.all.aae030.value=SysParam.opym;
	      //var year=Math.floor(SysParam.opym/100);
		 //var month=SysParam.opym%100-1;
		//var d=new Date(year,month,1);
		//d.setMonth(d.getMonth()+document.all.aic003.value);
		//var year1=d.getYear();
		//var month1=d.getMonth()+1;
		  document.all.aic005.value=Date.addMonthYM(document.all.aae030.value,parseInt(n));
	   }else{
	   	  document.all.aae030.value=Date.addMonthYM(document.all.AIC162.value,1);
	   	  document.all.aic005.value=Date.addMonthYM(document.all.AIC162.value,parseInt(n)+1);
	   }
	   
	}
    
    function gettxsjSucc(response){
		//alert(response);
		document.all.txsj.value=response.data;
	
    }
	
	
	
	 function getaaz001suss(response){
	  var aab001=response.data;
	  if(aab001!=null&&aab001!=''){
			odin.Ajax.request(contextPath+"/com/insigma/siis/local/module/common/search/GetCorpInfoByCodeAction.do?method=getCorpInfoByCode",
							{'aab001':aab001},getCorpInfoSuccess,getCorpInfoFailure);
		}
		
	 }
	 
	 function getOrgInfo(response){
	 
	 	document.all.aaz001.value=response.data.aaz001;
	 }
	 
	 function save(){
	 	if(flag){
			if(document.all.aic005.value==''||document.all.aic005.value==null){
				alert("延缴时间未填写");
			}	 	
	 	} 
	 	if(document.all.aac001.value==''&&document.all.aac001.value==null){
	 		alert("请选择人员");
	 		return;
	 	}
	 	odin.submit(DelaypaymentJBYLForm,saveSuccess,null);
	 }
	 function saveSuccess(response){
	 	alert("保存成功");
	 	odin.billPrint("YB0000010","","aaz002 "+response.data,true);
	 	odin.reset();
	 	
	 }
	
	 
	 function changeTime(){
     	
     	var time = document.all.aic005.value;
     	var data=SysParam.opym;
     	if(time<data){
     		alert("延缴时间小于当前时间");
     		document.all.aic005.value='';
		}
	}
	function query(){}
	function compute(){}
	function changeaic004(){
		var aic004 =document.all.aic005.value;
		if(aic004==0){
		}
		if(aic004==1){
			flag=true;
			document.all.aic005.value=SysParam.opym;
		}
	
	}
				

