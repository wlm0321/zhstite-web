function query(){
	
}

function clear(){
	odin.reset();
}
function compute(){
	
}

 /////////////////////参保日期付初值/////////////////////
function insertAab050(){
       var aab050=SysParam.opym;
       document.all.aab050.value=aab050.toString().substr(0,4)+""+aab050.toString().substr(4,2);
}

 	function getAae140Success(response){
   		var eab031=null;
   		if(MDParam.param1==null||MDParam.param1=='')
  			eab031 = 1;
  		var ab02Store = Ext.getCmp('ab02').store;
		var ab02Data = new Array(response.data.length);
		for(var i = 0; i < response.data.length; i++){
			ab02Data[i] = new Ext.data.Record({});
			//ab02Data[i].data.eaz130 = response.data[i].eaz130;	//险种规则ID
			//ab02Data[i].data.eaz131 = response.data[i].eaz131;	//险种规则名
			//选择
			ab02Data[i].data.check = false;
			if(response.data[i].eaa018 == 1)
			    ab02Data[i].data.check = true;
			else{
				if(eab031!=null&&response.data[i].ezd001=='10'&&eab031=='1')
			    	ab02Data[i].data.check = true;
			    else
			    	ab02Data[i].data.check = false;
			}
			ab02Data[i].data.aaz040 = 0;//参保情况ID
  			ab02Data[i].data.aaz308 = 0;//参保事件ID
  			ab02Data[i].data.aaz001 = 0;//组织ID
  			ab02Data[i].data.eaz132 = 1;//类型
			ab02Data[i].data.aaa027 = response.data[i].aaa027;	//统筹区编码
			ab02Data[i].data.aae140 = response.data[i].aae140;	//险种类型
			ab02Data[i].data.aab033 = response.data[i].aab033;	//征收方式
  			var date=SysParam.opym;//系统当前业务期
	        ab02Data[i].data.aab050 = date.toString().substr(0,4)+"-"+date.toString().substr(4,2);//参保日期
	        ab02Data[i].data.aae030 = date.toString().substr(0,4)+"-"+date.toString().substr(4,2);//开始日期
	        ab02Data[i].data.aab051 = 1;//参保状态
			ab02Data[i].data.aaz289 = response.data[i].aaz289;	//征缴规则参数类别
			ab02Data[i].data.ezd001 = response.data[i].ezd001;	//特殊标志
  			var date=SysParam.opym;
  			ab02Data[i].data.aae035 = date.toString().substr(0,4)+"-"+date.toString().substr(4,2);//变更日期
  			ab02Data[i].data.aae160 = "新参保";
			ab02Data[i].data.eaa018 = response.data[i].eaa018;	//默认选中
			ab02Data[i].data.eaz138 = response.data[i].eaz138;	//默认选中
			ab02Data[i].data.eac086 = response.data[i].eac086;	//是否建账
		 }
  		 ab02Store.removeAll();
  		 ab02Store.add(ab02Data);
  		 //checkAllInsure();
    	var data = odin.ext.getCmp('ab02').store.data;
    	for(var i=0;i<data.length;i++){
  				if(MDParam.param1!=6){
  					checkInsure(i);
  				}	
    	}
  	}
  	
  		//////////险种关联////////////
  	function checkInsure(row)
  	{
  		var data = odin.ext.getCmp('ab02').store.data;
  		var eaz138=data.itemAt(row).get('eaz138');
  		var check=data.itemAt(row).get('check');
		var aaz289;
  		var array;
		if(eaz138!=null && eaz138!=''){
			array = eaz138.split(',');
			for(var i=0;i<data.length;i++){
				aaz289=data.itemAt(i).get('aaz289');
				for(var j=0;j<array.length;j++){
					if(array[j]==aaz289)
						judgecheck(i);
				}
			}
		}
  	}
  	
function checkoutaab001(){
	var aab001 = document.all.aab001_.value;
  		checkAab001(aab001,checkAab001Success,checkAab001Fail);
}

function checkAab001Success(response){
	if(response.data){
		document.all.aab001Flag.value = 1;
	}
}

function checkAab001Fail(response){
	odin.showErrorMessage(response);
}

////////////////判断手机号码//////////////////////
	function isMobile(obj)
	{
		var phone = obj.value;
		var phone2='';
		phone=phone.replace(/\s/g, "");//去掉所有空格
		phone=phone.replace(/\，/g, ",");//所有中文输入法的逗号换成英文输入法的逗号
		var str=new Array();
		str=phone.split(",");
		var s='手机号：';
		var b=0;
		for(var i=0;i<str.length;i++)
		{
			var flag=checkMobile(str[i]);
			if(flag==true)
			{
				phone2+=str[i];
				if(i!=str.length-1)
					phone2+=',';
			}
			else
			{
				if(str[i]!='')
				{
					s+=str[i]+'，';
					b++;
				}
				else
					if(i>0)
						phone2=phone2.replace(/\,*$/,'');
			}
		}
		if(b!=0)
			alert(s+'格式错误，请重新确认');
		obj.value=phone2;
	}
	////判断是否手机号码
	function checkMobile(obj)
	{
		var flag = false;
	    var reg1 =/^((\(\d{2,3}\))|(\d{3}\-))?(13|15|18)\d{9}$/;//判断手机
	    if (reg1.test(obj))
	        flag=true;
		return flag;
	}
	
	/////判断区号
	function checkCode(obj)
	{
		var code = obj.value;
		//alert("code="+code);
		code=code.replace(/\s/g, "");//去掉所有空格
		if(IsNumeric(code)==false&&code!='')
		{
			alert('区号全部为数字，请重新输入');
			obj.value='';
			return false;
		}
		else
			obj.value=code;
	}
	////////////判断固话号码//////////////////////////
	function isPhoneNumber(obj)
	 {
	 	var phone = obj.value;
		phone=phone.replace(/\s/g, "");//去掉所有空格
	 	var flag = false;   
        var reg0 =  /^(([0\+]\d{2,3}-)?(0\d{2,3})-)?(\d{7,8})(-(\d{3,}))?$/;   //判断固话
        if (reg0.test(phone))
        	flag=true;
        if(!flag){
            alert("固定电话'"+phone+"'格式不对(例:88305978)");
            obj.value="";
            return false;
        }
        else
        	obj.value=phone;
	}    
	
	  ///////////////////校验参保时间///////////////////////
    function checkAab050(obj){
       var aab050=document.all.aab050.value;
			aab050=aab050.replace(/\s|\-/g, "");//去掉所有空格及"-"
       var date=SysParam.opym;
       if(aab050!=""&&aab050!=null){
	       if(aab050.length<6){
	          alert("参保时间格式过短，手动输时正确的格式为『198410』！");
	          document.all.aab050.value=year+"-"+month;
	          return false;
	       }
	       if((aab050-date>0)==true){
	          alert("参保时间不能大于业务年月！");
	          document.all.aab050.value=date.toString().substr(0,4)+"-"+date.toString().substr(4,2);
	          return;
	       }
	       obj.value=aab050.substr(0,4)+"-"+aab050.substr(4,2);
       }
       changeGridTime();
    }
    /////////将表格外的参保时间，赋给Grid的参保、开始、变更时间/////////
    function changeGridTime()
    {
    	var aab050 = document.all.aab050.value;
			aab050=aab050.replace(/\s/g, "");//去掉所有空格
   		var data = odin.ext.getCmp('ab02').store.data;
   		for(var i=0;i<data.length;i++)
   		{
   			data.itemAt(i).set('aab050',aab050);
   			data.itemAt(i).set('aae030',aab050);
   			data.itemAt(i).set('aae035',aab050);
   		}
    }
    
    	/////////////数字判断函数IsNumeric()/////////////////
	function IsNumeric(oNum) 
	{ 
	  if(!oNum) return false; 
	  var strP= /^[0-9]+.?[0-9]*$/; 
	  if(!strP.test(oNum)) return false; 
	  try{ 
	  if(parseFloat(oNum)!=oNum) return false; 
	  } 
	  catch(ex) 
	  { 
	   return false; 
	  } 
	  return true; 
	}
////////////////保存操作////////////////////////
  	function save()
  	{	
	odin.ext.getCmp('ab02').stopEditing(); 
	var listStore=Ext.getCmp("ab02").store;
	var ab02Data=new Array(listStore.data.length);
	if(listStore.data.length==0){
		alert("没有增加的险种，请不要点击保存");
		return false;
	}
	
	var temp = 0;
	for(i=0;i<listStore.data.length; i++){
		if(listStore.data.itemAt(i).get("check")!=null && listStore.data.itemAt(i).get("check")!=false && listStore.data.itemAt(i).get("check")!="0"){
			temp = temp+1;
		}
	}
	if(temp == 0){
		alert("请选择一个险种，再保存");
		return false;
	}
	if(temp > 1){
		alert("只能选择一个险种，请重新选择");
		return false;
	}
 		
		if(document.all.aab001Flag.value==1){
			if(document.all.aab050.value=="")
	  	    {
	  	       alert("参保日期不能为空");
	  	       return false;
	  	    }
	  	   // odin.ext.getCmp('ab02').stopEditing();
	  	    odin.getGridJsonData("ab02"); 
	  	    var aab001=document.all.aab001_.value;
	  	    if(aab001==''||aab001==null){
	  	    	alert("请输入单位编码");
	  	    	return false;
	  	    }
	  	    else
	  	    {
	  	    	document.all.aab001.value = document.all.aab001_.value;
	    		odin.submit(document.HZYLInsureRegForm,saveSuccess,saveFail);
	  	    }
		}
    }
    
      function saveSuccess(response)
    {  
    	aaz001=response.data.aaz001;
    	alert('保存成功' + "\r\n" + '单位编码:' + document.all.aab001_.value);
    		//alert('保存成功');
    		odin.reset();
    }
    function saveFail(response){
        odin.showErrorMessage(response);
    }

