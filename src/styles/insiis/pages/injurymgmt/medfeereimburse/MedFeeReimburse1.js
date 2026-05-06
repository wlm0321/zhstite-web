	var canSave = false;
	var selectRow = null; 
	var canCount = true;
	var rowNum = null;
	var rowTemp = null;
  /**
	* 搜索条选择的时候调用的方法
	*/
	function doSelect(record,regdata){
		//人员ID
		document.all.aac001.value = record.aac001;
		//人员证件编码 
		document.all.aae135.value = record.aae135;
		//人员姓名
		document.all.aac003.value = record.aac003;
		//工伤发生时间
		document.all.alc020s.value = odin.Ajax.formatDate(regdata.alc020);
		var alc020 = odin.Ajax.formatDate(regdata.alc020);
    	var alc020s = alc020.replace("-","");
		document.all.alc020.value = alc020s.replace("-","");
		//工伤时所在单位
		document.all.aaz001.value = regdata.aaz001;
		//工伤认定ID
		document.all.aaz127.value = regdata.aaz127;
		
		var aac001 = document.all.aac001.value;
		var aaz001 = document.all.aaz001.value;	
		checkArrearage(aac001,aaz001,checkArrearageSucc,null);
	}
	//？
  function doTab1(obj){
		if(window.event.keyCode == "0x09"){
			time(obj);
		}
   }
   
   function doTab(obj){
		if(window.event.keyCode == "0x09"){
			queryQualification1(obj);
		}
   }
	
	//报销类型
	function filterAka078(){}
	
		//开始时间  
	function time(obj){
		var start1=document.all.aae030.value;
		if(controlDate(obj,start1.length)==false){
        	document.all.aae030.value="";
       	}
	   var startDate=document.all.aae030.value;
	   var date=new Date();
	   var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
	   var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
	   var sysdate=date.getFullYear()+"-"+mm+"-"+dd;
	   if((startDate!="")&&(startDate>sysdate)){
			odin.alert("不能大于今天!");
			document.all.aae030.value="";
		}   
	}
	
		
		
		
		// 结束时间
	function queryQualification1(obj){
  		var start1=document.all.aae031.value;
		if(controlDate(obj,start1.length)==false){
        	document.all.aae031.value="";
       	}
  		var startDate=document.all.aae030.value;
		var endDate=document.all.aae031.value;
		var date=new Date();
		var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
		var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
		var sysdate=date.getFullYear()+"-"+mm+"-"+dd;
		if((endDate!="")&&(endDate>sysdate)){
			odin.alert("不能大于今天");
			document.all.aae031.value="";
			return;
			}
		if((startDate!="")&&(endDate!="")&&(startDate>endDate)){
			odin.alert("结束时间不能小于开始时间!");
			document.all.aae031.value="";
			return;
			}
			if(document.all.aac001.value==""){
				odin.alert("请先选择人员!");
				return;
			}
		var aac001=document.all.aac001.value;
		var aae031=document.all.aae031.value;
		var mrriDTO = {};
		mrriDTO.cnb="c";
		mrriDTO.aac001=document.all.aac001.value;
  		mrriDTO.aae031=document.all.aae031.value;
  		mrriDTO.aae030=document.all.aae030.value;
  		queryQualification(mrriDTO,queryQualificationSuccess,null); 
  		var person = {};
		person.aac001 = document.all.aac001.value;
		person.eae020 = document.all.eae020.value; //医保大险种
		person.aae031 = document.all.aae031.value.toString().replace(/(-)/g,"");
		personSelected(person);		
  	}
  	
  	function queryQualificationSuccess(response){
  		if(response.data.cnbbj==-1){
  			odin.alert("该人员没有参加基本医疗，不能报销");
  			return;
  		}
  		document.all.akc021.value=response.data.akc021;
  		document.all.eae020.value=response.data.eae020;
  		var aka130=document.all.aka130.value;
	    var aac001=document.all.aac001.value;
	    var aae031=document.all.aae031.value;
	    var aae030=document.all.aae030.value;
	    var qemDTO = {};
	    qemDTO.aka130=aka130;
	    qemDTO.aac001=aac001;
	    qemDTO.aae031=aae031;
	    qemDTO.aae030=aae030;
  	}
		// 
		//
	

