/**
 * 单位参保登记
 * @author 周兆巍
 */
 //////根据行政编码获取可选的镇、街道/////////
 //检验组织机构代码
 function checkorg(obj)
 {
 	var code = obj.value;
		//alert("code="+code);
		code=code.replace(/\s/g, "");//去掉所有空格
		//alert(code.length);
		
		if(code.length!='1'&&code.length!='8')
		{
			obj.value='';
			alert('长度不对（8位）');
			
		}
		else{
			if(IsOrgNumeric(code)==false&&code!='')
			{
				alert('输入数字或者大写字母');
				obj.value='';
				return false;
			}
			else
			{
				obj.value=code;
			}
		}
 
 	
 	//[a-zA-Z0-9]*
 }

function Validate(obj)
{
	var objnum = obj.value;
	if(objnum=='X')
	{
		objnum=10;
	}
	if(objnum=='0')
	{
		objnum=11;	
	}
	var num=document.all.aab003_.value;
	//alert(num);
	
	//获得加权参数
	var a=new Array(3,7,9,10,5,8,4,2);
	//将num拆分到数组
	var b=new Array(num.charAt(0),num.charAt(1),num.charAt(2),num.charAt(3),
				num.charAt(4),num.charAt(5),num.charAt(6),num.charAt(7));
	
	for(var i=0;i<8;i++)//转换大写字母；
	{
		if(!(0<=b[i]&&b[i]<=9))
		{
			var bt=b[i].charCodeAt(0);
			b[i]=bt-55;//"A"的ascii码为65；
			//alert(b[i]);
		}	
	}
	//数加权
	var sum=0;
	for(var j=0;j<8;j++)
	{
		sum+=a[j]*b[j];
	}
	
	var mod=0;
	mod=sum%11;
	
	var om=parseInt(objnum)+parseInt(mod);
	
	if(om!=11)
	{
		obj.value='';
		alert("校验码有误，请重输。");
	}
	
	
}

function IsOrgNumeric(oNum) 
	{ 	 
	  var strP= /^[0-9A-Z]+.?[0-9A-Z]*$/;//判断是否是以数字或者大写字母组成的 
	  
	  if(!strP.test(oNum)) return false; 
	  else
	  return true; 
	}
	
   function	getEab009()
   {
    var aab301=document.all.aab301.value;
   	odin.setSelectValue("eab009",null);
   	clearEab009();
   	odin.setSelectValue("eab030",null);
   	clearEab030();
   	odin.setSelectValue("aab023",null);
   	clearAab023();
   	odin.loadDataForSelectStore('eab009','EAB009',aab301,null,true);
   }
   //////根据镇、街道获取可选的村、社区/////////
   function getEab030()
   {
    odin.setSelectValue("eab030",null);
   	clearEab030();
   	var eab009=document.all.eab009.value;
   	odin.loadDataForSelectStore('eab030','EAB030',eab009,null,true);
   	
   	//////////增加镇、街道与主管部门联动功能2012年11月8日 09:33:56////////
   	odin.setSelectValue("aab023",null);
   	var store = odin.ext.getCmp("aab023_combo").store;
   	var count = store.getCount();
	for(i=0;i<count;i++){ 
		store.remove(store.getAt(0));
	}
   	odin.loadDataForSelectStore('aab023','AAB023',eab009,null,true);
   	var store = Ext.getCmp('aab023_combo').store; 
   	if (store!=null){
   		var count = store.getCount();
		if (count>0){
			var data=store.getAt(0).get('key');
			odin.setSelectValue("aab023",data);
		}else{
//			var data=new Array(1);
//			data[0]={};
//	   		data[0].key="199";
//	   		data[0].value="其他";
//	   		odin.reSetSelectData("aab023_combo",data);
			odin.loadDataForSelectStore('aab023','AAB023',null,null,true);
	   		odin.setSelectValue("aab023","199");
		}
   	}else{
//   		var data=new Array(1);
//   		data[0]={};
//   		data[0].key="199";
//   		data[0].value="其他";
//   		odin.reSetSelectData("aab023_combo",data);
   		odin.loadDataForSelectStore('aab023','AAB023',null,null,true);
   		odin.setSelectValue("aab023","199");
   	}
   	
   	//alert(document.all.aab023.value);
   }
   //////根据大行业获取小行业/////////
   function getAab022()
   {
   	odin.setSelectValue("aab022",null);
   	clearAab022();
   	var eab025=document.all.eab025.value;
   	eab025=eab025+"%";
   	var str="aaa102 like ('"+eab025+"')";
   	odin.loadDataForSelectStore('aab022','AAB022',null,str,true);
   	
   }
   function getAaa149valueSucc(response){
   	odin.setSelectValue("aaa149",response.data);
   }
   /////////清空镇/街道选项///////////
   function clearEab009()
   {
   	var store = odin.ext.getCmp("eab009_combo").store;
   	var count = store.getCount();
		for(i=0;i<count;i++){ 
			store.remove(store.getAt(0));
		}
   }
   /////////清空村/社区选项///////////
   function clearEab030()
   {
   	var store = odin.ext.getCmp("eab030_combo").store;
   	var count = store.getCount();
		for(i=0;i<count;i++){ 
			store.remove(store.getAt(0));
		}
   }
   /////////清空行业代码小///////////
   function clearAab022()
   {
   	var store = odin.ext.getCmp("aab022_combo").store;
   	var count = store.getCount();
		for(i=0;i<count;i++){ 
			store.remove(store.getAt(0));
		}
   }
   /////////清空主管部门///////////
   function clearAab023()
   {
   	var store = odin.ext.getCmp("aab023_combo").store;
   	var count = store.getCount();
		for(i=0;i<count;i++){ 
			store.remove(store.getAt(0));
		}
   }
  //////////////单位编号获得//////////////
   function checkAab001()
    {
    	var aab001_ = document.all.aab001_.value;
		aab001_=aab001_.replace(/\s/g, "");//去掉所有空格
		/*
        if(aab001_!=""){
	    if(IsNumeric(aab001_)==false)
		{
			alert("请输入数字");
			document.all.aab001_.value="";
			document.all.aab001_.focus();
			return false;
		}
		* */
		changeAab001();
	   //}
    }
    ////////////////获取单位编码/////////////
  	function getAab001(){
  		/*var aab004=document.all.aab004_.value;
  		document.all.aab004_.value=aab004;
  		if(aab004!=""){
               createEab001(aae044,getEab001Success,null);
	  	}*/
	  	createAab001(getAab001Success,checkAab001IsExistOrNotFail);
  	} 	
  	function getAab001Success(response){
  		document.all.aab001_.value=response.data;
  		document.all.aab002.value='100'+response.data;
  		alert(document.all.aab002.value);
  	} 
  //////////////社保登记证号获得/////////////
    function getAab002(){
    	createAab002(getAab002Success,null);
  	} 	
  	function getAab002Success(response){
  		document.all.aab002.value=response.data;
  		save();
  		} 
  	 //////////////组织机构代码获得//////////////
  	 /*
   function checkAab003()
    {
        if(document.all.aab003.value!=""){
	    if(IsNumeric(document.all.aab003.value)==false)
		{
		alert("请输入数字");
		document.all.aab003.value="";
		return false;
		}
	   }
    }
    * */
  	////////////校验邮编是否是数字////////////
  	function checkAae007()
  	{
  		var aae007 = document.all.aae007.value;
		aae007=aae007.replace(/\s/g, "");//去掉所有空格
  	   if(aae007!=""){
	    if(IsNumeric(aae007)==false)
		{
		alert("请输入数字(例:310015)");
		return false;
		}
	   }
  	}
  	////////////判断身份证号码格式函数////////////
	function checkPersonIDCard() 
	{
        var StrNumber=document.all.aae046.value;
		StrNumber=StrNumber.replace(/\s/g, "");//去掉所有空格
		//公民身份号码是特征组合码，
		//排列顺序从左至右依次为：六位数字地址码，八位数字出生日期码，三位数字顺序码和一位数字校验码
		
		//身份证号码长度判断
		if(StrNumber.length<15||StrNumber.length==16||StrNumber.length==17||StrNumber.length>18)
		{
		alert("填写的身份证号码长度不正确，请重新输入!");
		document.all.aae046.value='';
		return false;
		}
		//身份证号码最后一位可能是超过100岁老年人的X.X也可以代表是阿拉伯数字10的意思
		//所以排除掉最后一位数字进行数字格式测试，最后一位数字有最后一位数字的算法
		
		var Ai;
		if(StrNumber.length==18)
		{
		Ai = StrNumber.substring(0,17);
		}
		else
		{
		Ai =StrNumber.substring(0,6)+"19"+StrNumber.substring(6,9);
		}
		//调用数字判断函数IsNumeric()
		if(IsNumeric(Ai)==false)
		{
		alert("身份证号码数字字符串不正确，请重新填写!");
		document.all.aae046.value='';
		return false;
		}
		checkIdCard(StrNumber,checkIdCardSuccess,null);
	}
	function checkIdCardSuccess(response){
	    if(response.data=="Error"){
	      alert("身份证的格式不正确，请修改！");
		  document.all.aae046.value='';
	      return false;
        }else{
          document.all.aae046.value=response.data;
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
	    var reg1 =/^((\(\d{2,3}\))|(\d{3}\-))?(13|15|17|18|19)\d{9}$/;//判断手机
	    if (reg1.test(obj))
	        flag=true;
		return flag;
	}
	/////判断传真号/////////////
	function checkTax()
	{
		var eac150=document.all.eac150.value;
		eac150=eac150.replace(/\s/g, "");//去掉所有空格
		var pattern =/^(([0\+]\d{2,3}-)?(0\d{2,3})-)(\d{7,8})(-(\d{3,}))?$/;
		if(eac150!=""&&eac150!=null)
		{
			if(!pattern.exec(eac150))
			{
				alert('请输入正确的传真号码:格式为国家代码(2到3位)-区号(2到3位)-电话号码(7到8位)-分机号(3位)"');
				return false;
			}
		}
	}
  	////////////////险种信息的获得/////////////////
  	function getAae140(){
  		var eab014=document.all.eab014.value;//单位属性
  		var aab019=document.all.aab019.value;//单位类型
  		var eab031=document.all.eab031.value;//双低标志
  		var aab022=document.all.aab022.value;//行业类型
  		if(aab019=='10')
  		{
  			odin.setSelectValue('aab020','150');//经济类型默认其他
  			//odin.setSelectValue('eab025','03');//经济类型默认其他
  			odin.setSelectValue('aab006','01');//企业单位，执照种类默认为"企业法人营业执照"
			Ext.getCmp('mygroupBox1').expand();
			//Ext.getCmp('mygroupBox2').expand();
  		}
  		if(aab019!='10')
  		{
  			odin.setSelectValue('aab006','');//非企业单位，执照种类默认为空
			Ext.getCmp('mygroupBox1').collapse();
			//Ext.getCmp('mygroupBox2').collapse();
			Ext.getCmp('mygroupBox3').collapse();
  		}
  		if(aab019>='20'&&aab019<='24')//事业单位
  		{
  			odin.setSelectValue('aab020','900');//经济类型默认其他
  			//odin.setSelectValue('eab025','19');//行业默认“公共管理和社会组织”
			Ext.getCmp('mygroupBox1').collapse();
			//Ext.getCmp('mygroupBox2').collapse();
			Ext.getCmp('mygroupBox3').collapse();
  		}
  		if(aab022 != null && aab022 !=""  ){
  			getEa33Info(eab014,aab019,eab031,aab022,getAae140Success,null);
  			getAaa149value("AAB022",document.all.aab022.value,getAaa149valueSucc,null);
  		}
            
        
  	}  	
   	function getAae140Success(response){
   		var eab031=null;
   		if(MDParam.param1==null||MDParam.param1=='')
  			eab031 = document.all.eab031.value;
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
		 //111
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
  	var unitsStore=Ext.getCmp("ab02").store;
  	var aae140=Ext.getCmp(grid).store.data.itemAt(rowIndex).get("aae140");
		var check=Ext.getCmp(grid).store.data.itemAt(rowIndex).get("check");
			var personStore=Ext.getCmp("ab02").store;
		if((aae140=="20" || aae140=="21"|| aae140=="40")&&(check==true)){
		//医保系统分离：生育医保险种绑定-20200526沈佳/诸敏强初次测试
			for(var i=0;i<unitsStore.data.length;i++){
				var aae140_next=Ext.getCmp("ab02").store.data.itemAt(i).get('aae140');
				if(aae140_next=="21"||aae140_next=="20"||aae140_next=="40"){
					unitsStore.data.itemAt(i).set("check",true);
				}
			}	
		}else if((aae140=="20" || aae140=="21"||aae140=="40")&&(check==false)){
				for(var i=0;i<unitsStore.data.length;i++){
					var aae140_next=Ext.getCmp("ab02").store.data.itemAt(i).get('aae140');
					if(aae140_next=="21"||aae140_next=="20"||aae140_next=="40"){
						unitsStore.data.itemAt(i).set("check",false);
					}
					
				}
		}
  	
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
  	function judgecheck(row)
  	{
  		var data = odin.ext.getCmp('ab02').store.data;
  		var eaz138=data.itemAt(row).get('eaz138');
  		var array=null;
  		var check = false;
  		var num=0;
  		if(eaz138!=null && eaz138!=''){
			array = eaz138.split(',');
			for(var i=0;i<data.length;i++){
				aaz289=data.itemAt(i).get('aaz289');
				check=data.itemAt(i).get('check');
				for(var j=0;j<array.length;j++){
					if(array[j]==aaz289&&check==true)
						num++;
				}
  			}
  			if(num>0)
  				data.itemAt(row).set('check',true);
  			else
  				data.itemAt(row).set('check',false);
  		}
  		else
  			data.itemAt(row).set('check',check);
  	}
/*
  	function checkInsure(row)
  	{
  		if(MDParam.param1=='6')
  			return false;
  		var data = odin.ext.getCmp('ab02').store.data;
  		var basic_tong=0;//记录已勾选的基本医疗-统帐的数目
  		var basic_dan=0;//记录已勾选的基本医疗-单统的数目
  		var basic_zhiguan_y=0;//记录已勾选的基本医疗-直管建账的数目
  		var basic_zhiguan_n=0;//记录已勾选的基本医疗-直管不建账的数目
  		var added_tong=0;//0表示补充医疗-统帐未勾选；1表示已选。
  		var added_dan=0;//0表示补充医疗-单统未勾选；1表示已选。
  		var added_zhiguan_y=0;//0表示补充医疗-直管建账未勾选；1表示已选。
  		var added_zhiguan_n=0;//0表示补充医疗-直管不建账未勾选；1表示已选。
  		var row_tong=null;
  		var row_dan=null;
  		var row_zhiguan_y=null;
  		var row_zhiguan_n=null;
  		if((data.itemAt(row).get('aae140')=='20'||data.itemAt(row).get('aae140')=='21'))
  		{
  		for(var i=0;i<data.length;i++){
  			if(data.itemAt(i).get('aae140')=='20'&&data.itemAt(i).get('check')==true&&data.itemAt(i).get('aaz289')!='2011'){
  				if((data.itemAt(i).get('aaz289')>='2006'&&data.itemAt(i).get('aaz289')<='2008')||data.itemAt(i).get('aaz289')=='2003')
  					basic_dan++;//统计选中的基本医疗-单统的个数
  				else
  				{
  					if(data.itemAt(i).get('aaz289')>='2001'&&data.itemAt(i).get('aaz289')<='2005'&&data.itemAt(i).get('aaz289')!='2003')
  						basic_tong++;//统计选中的基本医疗-统帐的个数
  					else
  						if(data.itemAt(i).get('aaz289')=='2015')
  							basic_zhiguan_n++;//统计选中的基本医疗-直管不建账的个数
  						else
  							basic_zhiguan_y++;//统计选中的基本医疗-直管建账的个数
  				}
  			}
			if(data.itemAt(i).get('aae140')=='21'&&data.itemAt(i).get('aaz289')!='2012'){
				if(data.itemAt(i).get('aaz289')=='2102'){
					row_dan=i;
					if(data.itemAt(i).get('check')==true)
						added_dan=1;//补充医疗-单统已勾选
				}
				if(data.itemAt(i).get('aaz289')=='2103'){
					row_zhiguan_y=i;
					if(data.itemAt(i).get('check')==true)
						added_zhiguan_y=1;//补充医疗-直管建账已勾选
				}
				if(data.itemAt(i).get('aaz289')=='2105'){
					row_zhiguan_n=i;
					if(data.itemAt(i).get('check')==true)
						added_zhiguan_n=1;//补充医疗-直管不建账已勾选
				}
				if(data.itemAt(i).get('aaz289')=='2101'){
					row_tong=i;
					if(data.itemAt(i).get('check')==true)
						added_tong=1;//补充医疗-统帐已勾选
				}
			}
  		}
  		if(data.itemAt(row).get('aae140')=='20'){//如果操作的是基本医疗
  			if(row_tong!=null){
	  			if(basic_tong>0)//有选中的基本医疗-统帐,则要选中补充医疗-统帐
	  				data.itemAt(row_tong).set('check',true);
	  			else
	  				data.itemAt(row_tong).set('check',false);
  			}
  			if(row_dan!=null){
	  			if(basic_dan>0)//有选中的基本医疗-单统,则要选中补充医疗-单统
	  				data.itemAt(row_dan).set('check',true);
	  			else
	  				data.itemAt(row_dan).set('check',false);
  			}
  			if(row_zhiguan_y!=null){
	  			if(basic_zhiguan_y>0)//有选中的基本医疗-直管建账,则要选中补充医疗-直管建账
	  				data.itemAt(row_zhiguan_y).set('check',true);
	  			else
	  				data.itemAt(row_zhiguan_y).set('check',false);
  			}
  			if(row_zhiguan_n!=null){
	  			if(basic_zhiguan_n>0)//有选中的基本医疗-直管不建账,则要选中补充医疗-直管不建账
	  				data.itemAt(row_zhiguan_n).set('check',true);
	  			else
	  				data.itemAt(row_zhiguan_n).set('check',false);
  			}
  		}
  		if(data.itemAt(row).get('aae140')=='21'){//如果操作的是补充医疗
  			if(added_tong==1&&basic_tong==0&&row_tong!=null){//选中补充医疗-统帐，未选中基本医疗-统帐,则默认基本医疗-统帐全部选中
  				for(var i=0;i<data.length;i++){
					if(data.itemAt(i).get('aae140')=='20'){
						if((data.itemAt(i).get('aaz289')>='2001'&&data.itemAt(i).get('aaz289')<='2005')&&data.itemAt(i).get('aaz289')!='2003')
							data.itemAt(i).set('check',true);
					}
  				}
  			}
  			if(added_tong==0&&basic_tong>0&&row_tong!=null){//未补充医疗-统帐，选中基本医疗-统帐,则默认基本医疗-统帐全部不选中
  				for(var i=0;i<data.length;i++){
					if(data.itemAt(i).get('aae140')=='20'){
						if((data.itemAt(i).get('aaz289')>='2001'&&data.itemAt(i).get('aaz289')<='2005')&&data.itemAt(i).get('aaz289')!='2003')
							data.itemAt(i).set('check',false);
					}
  				}
  			}
  			if(added_dan==1&&basic_dan==0&&row_dan!=null)//选中补充医疗-单统，未选中基本医疗-单统,则默认基本医疗-单统全部选中
  			{
  				for(var i=0;i<data.length;i++){
					if(data.itemAt(i).get('aae140')=='20'){
							if((data.itemAt(i).get('aaz289')>='2006'&&data.itemAt(i).get('aaz289')<='2008')||data.itemAt(i).get('aaz289')=='2003')
							data.itemAt(i).set('check',true);
  					}
  				}
  			}
  			if(added_dan==0&&basic_dan>0&&row_dan!=null)//未补充医疗-单统，选中基本医疗-单统,则默认基本医疗-单统全部不选中
  			{
  				for(var i=0;i<data.length;i++){
					if(data.itemAt(i).get('aae140')=='20'){
							if((data.itemAt(i).get('aaz289')>='2006'&&data.itemAt(i).get('aaz289')<='2008')||data.itemAt(i).get('aaz289')=='2003')
  							data.itemAt(i).set('check',false);
  					}
  				}
  			}
  			if(added_zhiguan_y==1&&basic_zhiguan_y==0&&row_zhiguan_y!=null)//选中补充医疗-直管，未选中基本医疗-直管建账,则默认基本医疗-直管建账全部选中
  			{
  				for(var i=0;i<data.length;i++){
					if(data.itemAt(i).get('aae140')=='20'){
						if(data.itemAt(i).get('aaz289')>='2009'&&data.itemAt(i).get('aaz289')<='2014'&&data.itemAt(i).get('aaz289')!='2011')
							data.itemAt(i).set('check',true);
  					}
  				}
  			}
  			if(added_zhiguan_y==0&&basic_zhiguan_y>0&&row_zhiguan_y!=null)//未选补充医疗-直管，选中基本医疗-直管建账,则默认基本医疗-直管建账全部不选中
  			{
  				for(var i=0;i<data.length;i++){
					if(data.itemAt(i).get('aae140')=='20'){
						if(data.itemAt(i).get('aaz289')>='2009'&&data.itemAt(i).get('aaz289')<='2014'&&data.itemAt(i).get('aaz289')!='2011')
  							data.itemAt(i).set('check',false);
  					}
  				}
  			}
  			if(added_zhiguan_n==1&&basic_zhiguan_n==0&&row_zhiguan_n!=null)//选中补充医疗-直管，未选中基本医疗-直管不建账,则默认基本医疗-直管不建账全部选中
  			{
  				for(var i=0;i<data.length;i++){
					if(data.itemAt(i).get('aae140')=='20'){
						if(data.itemAt(i).get('aaz289')=='2015')
							data.itemAt(i).set('check',true);
  					}
  				}
  			}
  			if(added_zhiguan_n==0&&basic_zhiguan_n>0&&row_zhiguan_n!=null)//未选补充医疗-直管，选中基本医疗-直管不建账,则默认基本医疗-直管不建账全部不选中
  			{
  				for(var i=0;i<data.length;i++){
					if(data.itemAt(i).get('aae140')=='20'){
						if(data.itemAt(i).get('aaz289')>='2015')
  							data.itemAt(i).set('check',false);
  					}
  				}
  			}
  		}
  		}
  	}
  	* */
/**
 * 判断险种是否可选
 * 1:如果是暂停缴费状态，不可选
 * 2：低保险种只有双低单位可选
 */
 /*
  function checkInsure(row)
  {
   var data = odin.ext.getCmp('ab02').store.data;
   var eab031 = document.all.eab031.value;
    if(data.itemAt(row).get('aab051')== 2 && data.itemAt(row).get('check')==true)//险种是否暂停缴费
    {
   	  alert("要恢复暂停状态的险种，请去'单位缴费暂停或恢复'页面");
   	  data.itemAt(i).set('check',false);
   	  return false;
   	}
   	if(eab031 == 0 && data.itemAt(row).get('ezd001')==10 && data.itemAt(row).get('check')==true)//是否双底单位
   	{
   	  alert("只有双低单位才可以参保低保险种");
   	  data.itemAt(i).set('check',false);
   	  return false;
   	}
  }
  * */
  ///////全选时触发判断////////////
  /*
  function checkAllInsure()
  {
  	var data = odin.ext.getCmp('ab02').store.data;
  	var eab031 = document.all.eab031.value;
  	var m=n=0;
  	
  	for(var i=0;i<data.length;i++){
   	 if(data.itemAt(i).get('aab051')== 2 && data.itemAt(i).get('check')==true){//险种是否暂停缴费
   	   data.itemAt(i).set('check',false);
   	   m++;
   	   }
   	 if(eab031 != "" && eab031 == 0 && data.itemAt(i).get('ezd001')==10 && data.itemAt(i).get('check')==true){//是否双低单位
   	   data.itemAt(i).set('check',false);
   	   n++;
   	   }
    }
    if(m>0 && n>0){
    	 alert("要恢复暂停缴费的险种，请去'单位缴费暂停或恢复'页面。只有双低单位可以参保低保险种");
    	 return false;
    }
    if(m>0){
   	   	 alert("要恢复暂停缴费的险种，请去'单位缴费暂停或恢复'页面");
   	     return false;
    }
    if(n>0){
   	     alert("只有双低单位才可以参保低保险种");
   	     return false;
    }
  }
  * */
  	////////////////保存操作////////////////////////
  	function save()
  	{
  		var s=MDParam.param1;//获取模块参数1的值
		if(s==null || s == ""){
  			if(!(document.all.aab019.value == '60' || document.all.aab019.value == '70')){
  				if(document.all.aab003_.value == null || document.all.aab003_.value == '' || document.all.aab003.value == null || document.all.aab003.value == ''){
  					alert("当单位类型不是'城镇个体工商户'和'城镇个体工商户（比照企业）'是'组织机构代码'为必录项目");
  					return false;
 	 			}
 	 		}
		}
  		
  		
		if(document.all.aab001Flag.value==1){
			if(document.all.aab050.value=="")
	  	    {
	  	       alert("参保日期不能为空");
	  	       return false;
	  	    }
	       if(MDParam.param1=='')
	       {
		  	if(checkAae047(null)==false)//校验成立日期
		  		return false;
	  	   	if(checkAab030()==false)
	  	    	return false;
		  	//if(checkPersonIDCard(null)==false)//身份证号码
		  	    //return false;
	       }
	    	if(checkAe52()==false)
	    		return false;
	  	    odin.ext.getCmp('ab02').stopEditing();
	  	    odin.ext.getCmp('ae52').stopEditing();  
	  	    odin.getGridJsonData("ab02"); 
	  	    odin.getGridJsonData("ae52");
	  	    var aab001=document.all.aab001_.value;
	  	    if(aab001==''||aab001==null)
	  	    	getAab001();
	  	    else
	  	    {
	         var aab002=document.all.aab002.value;
	         if(aab002==''||aab002==null)
	  	    	getAab002();
	  	     else
	    		//odin.submit(document.InsureRegForm,saveSuccess,saveFail);
	    		produceAaz001(getAaz001Succ,getAaz001Fail);
	  	    }
		}else{
			produceAab001(proAab001newSuccess,proAab001Fail);
		}
  	    /*
        if(aab001=="")
        {
            odin.confirm("单位编码没有输入，是否自动生成？",doOtherForAab001,"提示");
            return false;
        }
        if(aab001.length>14){
            odin.error("单位编码长度超过10位,不允许保存！！",doOtherXX,"提示");
            return false;
        }
         if(aab002=="")
        {
            odin.confirm("社保登记证号没有输入，是否自动生成？",doOtherForAab002,"提示");
            return false;
        }
        if(aab002.length>10){
            odin.error("社保登记证号长度超过10位,不允许保存！！",doOtherXX,"提示");
            return false;
        }
        * */
        /*
        var flag=checkMainOrg();
        if(flag == "true")
        {
  	      odin.alert('必须选择主单位'); 
       	  document.all.eab012.focus();
        }
        * */
    }
    /*
    function doOtherForAab001(btn){
    	if(btn=="ok"){
    		getAab001();
    	}
    }
     function doOtherForAab002(btn){
    	if(btn=="ok"){
    		getAab002();
    	}
    }
    function doOtherXX(){
    	odin.reset();
    	return false;
    }
  */
    var aab002,aaz001; 
    
    function getAaz001Succ(response){
    	document.all.aaz001.value=response.data;
    	odin.submit(document.InsureRegForm,saveSuccess,saveFail);
    }
    
    function getAaz001Fail(response){
    	odin.showErrorMessage(response);
    }
    
    function saveSuccess(response)
    {  
    	aab002=response.data.aab002;
    	aaz001=response.data.aaz001;
    	odin.billPrint("JX02011003","","aab001 "+response.data.aab001,true);
    	alert('保存成功' + "\r\n" + '单位编码:' + document.all.aab001_.value);
    		//alert('保存成功');
    		odin.reset();
    	/*
    	var eab014=document.all.eab014.value;
    	if(eab014=='0')
    		odin.confirm("保存成功，登记证号为{"+aab002+"},是否打印社保登记证",doOther,"提示");
    	else
    	{
    		alert('保存成功');
    		odin.reset();
    	}		
    	* */
    }
    function saveFail(response){
        odin.showErrorMessage(response);
    }
    function doOther(btn)
    {   
    	if(btn=="ok"){
    		odin.billPrint("JX01010006","","AAZ001 "+aaz001,true);
    		odin.billPrint("JX01010005","","AAZ001 "+aaz001,true);
    		odin.reset();
    	}else{
    	    odin.reset();
    	}
    } 
     	
	//////////////////桌面清屏/////////////////
	
	function clear()
	{
		odin.reset();    	
	}

  	////////////////判断主从单位///////////////////////////
  /*
  	function checkMainOrg()
  	{
  	    var eab010=document.all.eab010.value;
  	    if(eab010 == "1")
  	    	return true;
  	    else
  	        return false;
  	}
  	* */
    /////////////////////////单位税号上放焦点//////////////////////////////////////	
    function OrgNameFocus(){
        document.all.aab030.focus();
    }	
    
    
    /////////////////////////////校验税号////////////////////////////////////
    function  checkAab030(){
  		var aab030=document.all.aab030.value;
		aab030=aab030.replace(/\s/g, "");//去掉所有空格
  		if(aab030!=""){
//		    if(IsNumeric(aab030)==false)
//			{
//			  alert("税号为15位的数字,当特殊情况时输0代替税号，这时险种的征收方式为不征收，大病除外");
//			  document.all.aab030.value="33040000";
//			  document.all.aab030.focus();
//			  return false;
//			} 
			if(aab030.length<15&&aab030!='0'){
			  //alert("税号长度短了，税号为15位的数字！");
			  document.all.aab030.focus();
			  return false;	  
			}
	  		if(aab030!=""){
	  			document.all.aab002.value=document.all.aab030.value;
	  			checkTaxid(aab030,checkAab030Success,null);
		  	}
		  	
	  	}
    }
    
    function getUnitsInfoSuccess(response){
    	//document.all.aab002.value = response.data.aab002;
    	document.all.aab004_.value = response.data.aab004;   	
    	if(response.data.aab004){
    	var test=new Array();
    	test.push(response.data.aab004);
    		var rs=window.showModalDialog(contextPath+"/pages/zxtxInterface/Zxtx.jsp?aab004="+response.data.aab004,test,"help:no;status:no;dialogWidth:50;dialogHeight:33");
    		
    	}
    	document.all.aae006.value = response.data.aae006;
    	document.all.aab007.value = response.data.aab007;
    	document.all.aae046.value = response.data.aae046;
    	document.all.aae048.value = response.data.aae048;
    	document.all.aae051.value = response.data.aae051;
    	document.all.aae045.value = response.data.aae045;
    	document.all.aae051.value = response.data.aae051;
    	document.all.aae045.value = response.data.aae045;
    	var aab022 = response.data.aaa105;
    	var eab025 = response.data.hy;
    	//alert(aab022);
    	//alert(eab025);
    	odin.setSelectValue("eab025",eab025);
    	odin.setSelectValue("aab022",aab022);
    	//getAaa149();
    	getAae140();
    	var aab019=document.all.aab019.value;
    	var grid1Store=Ext.getCmp("ae52").store;
	 	var grid1Data=new Array(response.data.lists.length-1);
	 	
	 	if((response.data.lists[0]).aae010!=""){
			for(var i=0,j=0;i<response.data.lists.length;i++){
//				alert(aab019);
//				alert((response.data.lists[i]).aaa082);
			if(((aab019 == '10' || aab019 == '60' || aab019 == '70') && (response.data.lists[i]).aaa082 == '211') || ((aab019 != '10' && aab019 != '60' && aab019 != '70')&&(response.data.lists[i]).aaa082 =='210')){
				 continue;
			}else{
				grid1Data[j]=new Ext.data.Record({});
//				alert((response.data.lists[i]).aaz311);
				grid1Data[j].data.aaz311=(response.data.lists[i]).aaz311;
				grid1Data[j].data.eaz132= 1;
				grid1Data[j].data.aaz001=(response.data.lists[i]).aaz001;
				grid1Data[j].data.aaa082=(response.data.lists[i]).aaa082;
				grid1Data[j].data.aae009=(response.data.lists[i]).aae009;
				grid1Data[j].data.aae008=(response.data.lists[i]).aae008;
				grid1Data[j].data.aae010=(response.data.lists[i]).aae010;
				
				j = j + 1;
				
			}
				
				
			}
			
			grid1Store.removeAll();
			grid1Store.add(grid1Data);
	 }
    }
    
    function getJXYRBDTOStub(){
        var aab030=document.all.aab030.value;
    	getJXYRBDTO(aab030,getjxyrbSuccess,null); 
    	
    }
    
    function getjxyrbSuccess(response){
    	document.all.aab004_.value = response.data.aab004; 
    	document.all.aae047.value = response.data.aae047; 
    	document.all.aae006.value = response.data.aae006;
    	odin.setSelectValue('aab021',response.data.aab021); 
    	odin.setSelectValue('aab019',response.data.bab028); 
		odin.setSelectValue('aab301',response.data.aab301);
		odin.setSelectValue('aaa149',response.data.aaa149);
		odin.setSelectValue('aab022',response.data.aab022);
		odin.setSelectValue('eab025',response.data.eab025);
		document.all.aae007.value = response.data.aae007;
		document.all.aae045.value = response.data.aab013;
		document.all.aae046.value = response.data.aac147;
		document.all.eac154.value = response.data.aab015;
		document.all.aae013.value = response.data.bab104;
		document.all.aab008.value = response.data.aab008;
		document.all.aae004.value = response.data.bab024;
		document.all.aae005_.value = response.data.bab025;
		document.all.eac101.value = response.data.bab026;
		getAae140();
		
    	
    }
    
    function checkAab030Success(response){
        var falg=response.data;
        if(falg){
        	var aab030=document.all.aab030.value;
        	getUnitsLandInfo(aab030,getUnitsInfoSuccess,null);
        }else{
        	alert('输入的税号已经存在，请重新输入');
        	getOrgBasepertyInfo();
        	//document.all.aab030.value="33040000";
       		document.all.aab030.focus();
        	return false; 
        }
    }
    
    ///////////////////获取税号重复单位的信息////////////////////////////
    /*
	function getOrgBasepertyInfo(){
	        var aab030=document.all.aab030.value;
	        document.all.aab030.value="";
			var rs=window.showModalDialog(contextPath+"/pages/organizationmgmt/insurereg/OrganizationProperty.jsp?aab030="+aab030+"",null,"scroll:no;help:no;status:no;center:yes;dialogWidth:24;dialogHeight:13");
			if(!rs){
				odin.reset();
			}
	}
	 */
    //////////////////校验执照号码//////////////////////////
    function checkAab007(){
        var aab007=document.all.aab007.value;
		aab007=aab007.replace(/\s/g, "");//去掉所有空格
        if(aab007!=""){
	        if(IsNumeric(aab007)==false)
			{
			  alert("执照号码必须全为数字！");
			  document.all.aab007.value="";
			  return false;
			} 	
		}
    }
    ///////////////////////过滤征缴费率////////////////////////
    function filterAaz289(e){
        var grid = e.grid;
        var record = e.record;
        var field = e.field;
        var originalValue = e.originalValue;
        var value = e.value;
        var row = e.row;
        var column = e.column;
        var cancel = e.cancel;
        var rowData = grid.store.getAt(row);
        var aae140 = rowData.get('aae140');
        //alert(field);
        //var filter = "aaa105="+aae140+"";
	    if(field == 'aaz289'){
           odin.loadDataForSelectStore('aaz289_filter','AAZ289',aae140,null);
        }
	    
    }
	/***************new filter***************/
	var  aaz289_filter_total_data = null;
	/**
	 * 新的过滤函数 jinwei
	 * @param {Object} e
	 */
	 /*
	function filterAaz289_new(e){
        var grid = e.grid;
        var record = e.record;
        var field = e.field;
        var originalValue = e.originalValue;
        var value = e.value;
        var row = e.row;
        var column = e.column;
        var cancel = e.cancel;
        var rowData = grid.store.getAt(row);
        var aae140 = rowData.get('aae140');
        //alert(field);
        //var filter = "aaa105="+aae140+"";
	    if(field == 'aaz289'){
			if(aaz289_filter_total_data==null){
				//加载所有下拉的数据
				var params = {};
				params.querySQL = " select * from v_aa10 where aaa100='AAZ289' ";
				params.sqlType = "SQL";
				var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
				aaz289_filter_total_data = odin.ext.decode(req.responseText).data.data;
			}
			loadSelectDataFromPage('aaz289_filter',aaz289_filter_total_data,aae140);
            //odin.loadDataForSelectStore('aaz289_filter','AAZ289',aae140,null);
        }
	    
    }
    * */
	/**
	 * 将后台过滤改为前台过滤  jinwei
	 * @param {Object} editorId
	 * @param {Object} selectTotalData
	 * @param {Object} aaa105
	 */
	 /*
	function  loadSelectDataFromPage(editorId,selectTotalData,aaa105){
		var selectArray = new Array();
		var index = 0;
		for(i=0;i<selectTotalData.length;i++){
			if(selectTotalData[i].aaa105 = aaa105){
				selectArray[index] = {};
				selectArray[index].key = selectTotalData[i].aaa102;
				selectArray[index].value = selectTotalData[i].aaa103;
				index ++;
			}
		}
		odin.reSetSelectData(editorId, selectArray);
	}
	* */
	/*************end  filter************/
    /////////////////////参保日期付初值/////////////////////
    function insertAab050(){
       var aab050=SysParam.opym;
       document.all.aab050.value=aab050.toString().substr(0,4)+"-"+aab050.toString().substr(4,2);
    }
    //////////////////校验发照日期/////////////////////////
    function checkAab008(obj){
        var aab008=obj.value;
		aab008=aab008.replace(/\s|\-/g, "");//去掉所有空格及"-"
		var date=SysParam.sysdate;
	    var year=date.getYear();
	    var month=date.getMonth()+1;
	    var day=date.getDate();  
        if(aab008!=""&&aab008!=null){
	       if(aab008.length<8){
	          alert("发照日期格式不对，手动输时正确的格式为『19841028』！");
	          document.all.aab008.value="";
	          return false;
	       }
	        if(month<10){
		          month="0"+month;
		       }
		       if(day<10){
		          day="0"+day;
		       }
		       var dateValue=year+""+month+""+day;   
		       if((aab008-dateValue>0)==true){
		          alert("成立日期不能大于当前日期！");
		          document.all.aab008.value="";
		          return;
		       }
	       /*
	        if((aab008-aab050>0)==true){
	          alert("发照日期不能大于参保日期！");
	          document.all.aab008.value="";
	          return false;
	       }*/
		doChangeDate(obj);  
		document.all.eab034.value=obj.value;
		//document.all.aae047.value=obj.value;
       }
    }
    /*
     //////////////////校验开工日期/////////////////////////
    function checkelb001(obj){
       var elb001=document.all.elb001.value;
       document.all.elb002.value="";
       var date=SysParam.sysdate;
       var year=date.getYear();
       var month=date.getMonth()+1;
       var day=date.getDate();
       document.all.elb003.value="";
     
       if(elb001!=""&&obj!=null){
	       if(elb001.length<8){
	          alert("开工日期格式不对，手动输时正确的格式为『19841028』！");
	          document.all.elb001.value="";
	          return false;
	       }
	       if(obj.value.indexOf("-")>-1){
	           elb001=elb001.substr(0,4)+""+elb001.substr(5,2)+""+elb001.substr(8,2);
	       }
	       if(month<10){
	          month="0"+month;
	       }
	       if(day<10){
	          day="0"+day;
	       }
	       var dateValue=year+""+month+""+day;
	       
	       if((elb001-dateValue<0)==true){
	          alert("开工日期早于当前日期！");
	          document.all.elb001.value="";
	          return false;
	       }    
	       doChangeDate(obj);  
	   }     
    }
     //////////////////输入天数/////////////////////////
     
     function ckeckelb003(){
        var elb001=document.all.elb001.value;
        var elb003=document.all.elb003.value;
        if(elb001==""||elb001==null){
           alert("请先输入开工日期");
           document.all.elb001.focus();
           return;
         }
  
   var len=elb003.length;
   for(i=0;i<len;i++){ 
    switch(elb003.charAt(i)) 
      {case "1": 
       case "2": 
       case "3": 
       case "4": 
       case "5": 
       case "6": 
       case "7": 
       case "8": 
       case "9": 
       case "0":break; 
       default :alert('输入天数不正确！');return; 
      } 
      
    } 
         
        getElb002(elb001,elb003,getElb002Success,getelb002fail,true,true);
     }
     
     function getElb002Success(response){
       var elb002=""+response.data;
       document.all.elb002.value=elb002.substr(0,4)+"-"+elb002.substr(4,2)+"-"+elb002.substr(6,2);
     }
     
     function getelb002fail(response){
        alert("不能自动获取竣工日期，可以自己输入");
     }
     
     fucntion getElb002Fail(response){
        alert("不能自动获取竣工日期，可以自己输入");
     }
    
     //////////////////校验竣工日期/////////////////////////
    function checkelb002(obj){
       var elb001=document.all.elb001.value;
       var elb002=document.all.elb002.value;
       if(elb001==""||elb001==null){
          alert("请先输入开工日期");
          document.all.elb001.focus();
          return;
       }
      
       var date=SysParam.sysdate;
       var year=date.getYear();
       var month=date.getMonth()+1;
       var day=date.getDate();       
       elb001=elb001.substr(0,4)+""+elb001.substr(5,2)+""+elb001.substr(8,2);
       if(elb002!=""&&obj!=null){
	       if(elb002.length<8){
	          alert("竣工日期格式不对，手动输时正确的格式为『19841028』！");
	          document.all.elb002.value="";
	          return false;
	       }
	       if(obj.value.indexOf("-")>-1){
	           elb002=elb002.substr(0,4)+""+elb002.substr(5,2)+""+elb002.substr(8,2);
	       }       
	       if(month<10){
	          month="0"+month;
	       }
	       if(day<10){
	          day="0"+day;
	       }
	       var dateValue=year+""+month+""+day;
	       if((elb002-elb001<0)==true){
	          alert("竣工日期不能早于开工日期！");
	          document.all.elb002.value="";
	          return false;
	       }    
	       if((elb002-dateValue<0)==true){
	          alert("竣工日期不能早于当前日期！");
	          document.all.elb002.value="";
	          return false;
	       } 
	       var elb001y=elb001.substr(0,4);
	       var elb002y=elb002.substr(0,4);
	       var elb002ym=elb002.substr(0,6);
	       var elb001ym=elb001.substr(0,6);
	       if(elb002y==elb001y){
	         document.all.elb003y.value="0";
	        
	         document.all.elb003m.value=parseInt(elb002ym)-parseInt(elb001ym)+parseInt(1);
	         document.all.elb003.value=parseInt(elb002ym)-parseInt(elb001ym)+parseInt(1);
	         
	       }else if(parseInt(elb002y)>parseInt(elb001y)){
	           var y=parseInt(elb002y)-parseInt(elb001y);
	         
	           var total_m=parseInt(y)*12+parseInt(elb002ym)%100-parseInt(elb001ym)%100+1;
	           document.all.elb003y.value=parseInt(parseInt(total_m)/12);
	           document.all.elb003m.value=parseInt(total_m)%12;
	           document.all.elb003.value=total_m;
	       }
	       doChangeDate(obj);  
       }  
    }
	       */
    //////////////////校验批准日期/////////////////////////
    function checkAae049(obj){
       var aae049=document.all.aae049.value;
		aae049=aae049.replace(/\s|\-/g, "");//去掉所有空格及"-"
		/*
       var aab050=document.all.aab050.value;
		aab050=aab050.replace(/\s|\-/g, "");//去掉所有空格及"-"
		* */
       var date=SysParam.sysdate;
       var year=date.getYear();
       var month=date.getMonth()+1;
       var day=date.getDate();
       if(aae049!=""&&obj!=null){
	       if(aae049.length<8){
	          alert("批准日期格式过短，手动输时正确的格式为『19841028』！");
	          document.all.aae049.value="";
	          return false;
	       }
	       if(month<10){
	          month="0"+month;
	       }
	       if(day<10){
	          day="0"+day;
	       }
	       var dateValue=year+""+month+""+day;
	       /*
	       if((aae049-aab050>0)==true){
	          alert("批准日期不能大于参保日期！");
	          document.all.aae049.value="";
	          return false;
	       }    */
	       if((aae049-dateValue>0)==true){
	          alert("批准日期不能大于当前日期！");
	          document.all.aae049.value="";
	          return false;
	       } 
	       doChangeDate(obj);  
       }  
    }
    ///////////////有效期-开始年月
    function checkEab034(obj)
    {
    	var eab034 = obj.value;
		eab034=eab034.replace(/\s|\-/g, "");//去掉所有空格及"-"
	    if(eab034!=''&&eab034!=null)
	    {
	       if(eab034.length<8){
	          alert("有效期开始日期格式过短，手动输时正确的格式为『19841028』！");
	          document.all.eab034.value="";
	          return false;
	       }
	    }
    	doChangeDate(obj);
    }
    /////////////有效期-结束年月
    function checkEab035(obj)
    {
    	var eab034 = document.all.eab034.value;
    	if(eab034==''||eab034==null)
    	{
    		alert('请先输入有效期开始日期');
    		document.all.eab035.value='';
    		return false;
    	}
		eab034=eab034.replace(/\s|\-/g, "");//去掉所有空格及"-"
    	var eab035 = obj.value;
		eab035=eab035.replace(/\s|\-/g, "");//去掉所有空格及"-"
	    if(eab035!=''&&eab035!=null)
	    {
	       if(eab035.length<8){
	          alert("有效期开始日期格式过短，手动输时正确的格式为『19841028』！");
	          document.all.eab035.value='';
	          return false;
	       }
	       if((eab035-eab034<0)==true)
	       {
	       		alert('有效期结束日期不能小于开始日期');
	       		document.all.eab035.value='';
	       		return false;
	       }
	    }
    	doChangeDate(obj);
    }
    ////////////////校验人员的成立日期/////////////// 
       function checkAae047(obj){
	       var aae047=document.all.aae047.value;
			aae047=aae047.replace(/\s|\-/g, "");//去掉所有空格及"-"
	       var aab050=document.all.aab050.value;
			aab050=aab050.replace(/\s|\-/g, "");//去掉所有空格及"-"
		   aab050+="31";
	       var date=SysParam.sysdate;
	       var year=date.getYear();
	       var month=date.getMonth()+1;
	       var day=date.getDate();  
	       if(aae047!=""&&obj!=null){
		       if(aae047.length<8){
		          alert("成立日期格式过短，手动输时正确的格式为『19841028』！");
		          document.all.aae047.value="";
		          return false;
		       }
		       if(month<10){
		          month="0"+month;
		       }
		       if(day<10){
		          day="0"+day;
		       }
		       var dateValue=year+""+month+""+day;
		       if((aae047-dateValue>0)==true){
		          alert("成立日期不能大于当前日期！");
		          document.all.aae047.value="";
		          return;
		       }
		       if((aae047-aab050>0)==true){
		          alert("成立日期不能大于参保日期！");
		          document.all.aae047.value="";
		          return;
		       }
		       doChangeDate(obj);
	       }    
    }
    ///////////////////校验参保时间///////////////////////
    function checkAab050(obj){
       var aab050=document.all.aab050.value;
			aab050=aab050.replace(/\s|\-/g, "");//去掉所有空格及"-"
       var aae047=document.all.aae047.value;
			aae047=aae047.replace(/\s|\-/g, "");//去掉所有空格及"-"
	   aae047=aae047.substr(0,6);
       var date=SysParam.opym;
       if(aab050!=""&&aab050!=null){
	       if(aab050.length<6){
	          alert("参保时间格式过短，手动输时正确的格式为『198410』！");
	          document.all.aab050.value=year+"-"+month;
	          return false;
	       }
	       if(aae047!=''&&aae047!=null)
	       {
		       if((aab050-aae047<0)==true){
		          alert("参保时间不能小于成立日期！");
		          document.all.aab050.value=year+"-"+month;
		          return;
		       }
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
    
    /////////////根据行业获取行业风险类别///////////////////
    function getAaa149(){
       var aab022=document.all.aab022.value;
       if(aab022!=""){
          getAaa149ByAab022(aab022,getAaa149Success,getAaa149Fail);
       }
    }
    function getAaa149Success(response){
       odin.setSelectValue("aaa149",response.data);
    }
    function getAaa149Fail(response){
       odin.showErrorMessage(response);
    }
    //////////////对时间格式的控制///////////////////
    function doChangeDate(obj){
		var date=obj.value;
		date=date.replace(/\s|\-/g, "");//去掉所有空格及"-"
		date = Date.parseDate(date,'Ymd');
		/*
		obj.value=date.substr(0,4)+"-"+date.substr(4,2)+"-"+date.substr(6,2);
		if(obj.value.indexOf("-")==-1){
			date = Date.parseDate(obj.value,'Ymd');
		}else{
			date = Date.parseDate(obj.value,'Y-m-d');
		}
		* */
		obj.value = date.format('Y-m-d');
    }
    ///////////////////////添加银行账户////////////
    function doAdd(){
    	//if(document.all.aab004.value!=""){
    	    //odin.addGridRowData('ae52',{aaa082:'',aae009:document.all.aab004_.value,aae008:'',aae010:''}); 
    	//}else{
    	    odin.addGridRowData('ae52',{aaz311:0,eaz132:1,aaz001:0,aaa082:'',aae009:'',aae008:'',aae010:''});
    	//}  
    	canSave=false; 
    } 
    /////////////////////减少一行银行账号////////////////////////////////////////
    function doCancel(){
			odin.confirm('是否删除选中行？',showResult2,'提示');
    }  
	showResult2 = function(btn){
		if(btn=="ok"){     
    	var grid=Ext.getCmp('ae52').store;
    	var records = odin.ext.getCmp('ae52').getSelectionModel().getSelections();
    	//records[0].get('aae009')//获取所删除记录的某一属性值
	    var count = records.length;
	    for(var i=0;i<count;i++)
		    grid.remove(records[i]);
		}         
	}  	
    //////////////校验银行帐户信息///////////////////
    function checkAe52()
    {
    	var data = odin.ext.getCmp('ae52').store.data;
    	var flag=true;
    	for(var i=0;i<data.length;i++)
    	{
    		var aaa082=data.itemAt(i).get('aaa082');//用途
    		var aae009=data.itemAt(i).get('aae009');//开户名
    		var aae008=data.itemAt(i).get('aae008');//开户银行
    		var aae010=data.itemAt(i).get('aae010');//银行账号
    		if(aaa082==''||aae009==''||aae008==''||aae010=='')
    		{
    			alert('银行账号信息必须填完全');
    			flag=false;
    			break;
    		}
    		if(IsNumeric(aae010)==false)
    		{
    			alert('银行账号要为数字');
    			flag=false;
    			break;
    		}
    	}
    	return flag;
    }
    /*   
	function checkAae010(e){
	    var grid = e.grid;
	    var record = e.record;
	    var field = e.field;
	    var originalValue = e.originalValue;
	    var value = e.value;
	    var row = e.row;
	    var column = e.column;
	    var sel_data;
	    if (odin.cueSelectArrayData.length > 0) {
		    eval("window." + field + "_select = odin.cueSelectArrayData; ");
	    }
	    if(eval("window."+field+"_select")){
	          sel_data  = eval(field+"_select");
	          for(i=0;i<sel_data.length;i++){
	              if(sel_data[i][1] == value){
	                  grid.store.getAt(row).set(field,sel_data[i][0]);
	              }
	          }
	    }  
	    var rowData=grid.store.getAt(row);
	    var aae010=rowData.get('aae010');
	    var aaa082=rowData.get('aaa082');
	    var aae009=rowData.get('aae009');
	    if(aaa082==""){
	     odin.alert("请输入银行帐户用途");
	    }
//	    if(field=='aae010'){
	    //if(!IsNumeric(aae010)||aae010.length!=19){
//	    if(!IsNumeric(aae010)){
//	              odin.alert("银行帐号必须是数字");
//	              rowData.set('aae010','');
//	           }
//	    }  
	 }
	 * */
	 /////////////////////回调失败////////////////////////////
	 function  failfun(response){
	 	odin.showErrorMessage(response);
	 } 
	 
	  
  	////////////////单位模糊查询////////////////////////////
    function OrgIntelligentSearch(searchText){
    	var response=checkTheInfoNumberIsOne(searchText,null,null);
    	var rs=checkTheInfoNumberIsOneSuccess(response);
    	return rs;
    	
    }	 
    ////////////////////智能获取单位信息////////////////////
    function intelligentSearch(searchText){
		if(searchText!=""){	    
			 odin.loadPageGridWithQueryParams("queryList",{searchText:searchText});	 
		}	  	
  	}
  	/*
  	/////////////////////校验是否需要分页///////////////////////////
    function checkTheInfoNumberIsOne(searchText,succfun,failfun){
	    var ODA_TRANSMIT_OBJECT = {};
	    ODA_TRANSMIT_OBJECT.searchText = searchText;
	    var req=odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/common/CheckTheInfoNumberIsOneAction.do?method=checkTheInfoNumberIsOne',
		  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},odin.ajaxSuccessFunc,null,false);
		return odin.ext.decode(req.responseText).data;
	}
  	/////////////////////根据税号获取单位信息////////////////////////
  	function getOrgInfoByAab030(aab030,succfun,failfun){
        var ODA_TRANSMIT_OBJECT = {};
        ODA_TRANSMIT_OBJECT.aab030 = aab030;
        var req=odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/common/GetOrgInfoByAab030Action.do?method=getOrgInfoByAab030',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},odin.ajaxSuccessFunc,null,false);			
		return odin.ext.decode(req.responseText);	  			
    }
 	/////////////////////根据单位名称获取单位信息////////////////////////
	function getOrgInfoByAae044(aae044,succfun,failfun){
		var ODA_TRANSMIT_OBJECT = {};
		ODA_TRANSMIT_OBJECT.aae044 = aae044;
		var req=odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/common/GetOrgInfoByAae044Action.do?method=getOrgInfoByAae044',
			  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},odin.ajaxSuccessFunc,null,false);		
		return odin.ext.decode(req.responseText);			  			
	}
	/////////////////////根据单位编码获取单位信息////////////////////////
	function getOrgInfoByEab001(eab001,succfun,failfun){
	    var ODA_TRANSMIT_OBJECT = {};
	    ODA_TRANSMIT_OBJECT.eab001 = eab001;
	    var req=odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/common/GetOrgInfoByEab001Action.do?method=getOrgInfoByEab001',
		  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},odin.ajaxSuccessFunc,null,false);		
		return odin.ext.decode(req.responseText);
	} 
	* */
	/////////////////////校验是否分页回调成功////////////////////////
	function checkTheInfoNumberIsOneSuccess(response){
		var numFalg=response.orgIntelligentSearchPara.numFalg;
		var doFalg=response.orgIntelligentSearchPara.doFalg;
     	if(numFalg==true){
	    	if(searchText!=""){
	    	  var rs=window.showModalDialog(contextPath+"/pages/organizationmgmt/common/OrgIntelligentSearch.jsp?searchText="+encodeURIComponent(encodeURIComponent(searchText))+"",null,"scroll:no;help:no;status:no;dialogWidth:34;dialogHeight:23");
	    	  if(rs!=null){
	    	  	  document.all.aab001_.value=rs.data.aab001;
	    	  	  document.all.aaz001.value=rs.data.aaz001;
	    	  	  document.all.aab004_.value=rs.data.aab004;
	    	  	  getAab030ByAab001(rs.data.aab001,getAab030ByAab001Success,getAab030ByAab001Fail);
	    	  }
	    	  return rs; 
	    	} 	 		
    	}else{
    		if(doFalg=='aab001'){
    			var rs=getOrgInfoByAab001(searchText,null,null);
    			successFun(rs);
    			return rs;
    		}
    		if(doFalg=='aab030'){
    			var rs=getOrgInfoByAab030(searchText,null,null); 
    			successFun(rs);
    			return rs;	
    		}
    		if(doFalg=='aab004'){
    			var rs=getOrgInfoByAab004(searchText,null,null);
    			successFun(rs);
    			return rs;			
    		}
    	}
	}
	/////////////////////回调成功////////////////////////
	function successFun(rs){
	  	  document.all.aab001_.value=rs.data.aab001;
	  	  document.all.aaz001_zhu.value=rs.data.aaz001;
	  	  document.all.aab004_.value=rs.data.aab004;
	  	  getAab030ByAab001(rs.data.aab001,getAab030ByAab001Success,getAab030ByAab001Fail);		
	}
	/////////////////////回调失败////////////////////////	
	function failFun(response){
		odin.showErrorMessage(response);
	}	 
    ////////////////////检验单位编码长度是否符合、是否重复///////////////////////////
    function changeAab001(){
    	var aab001=document.all.aab001_.value;
    	if(aab001!=null&aab001!=''){
	       if(!IsNumeric(aab001)){
	             alert("单位编码为数字，请重新输入");
	             document.all.aab001_.value="";
	             return false;
	        }
	    	checkAab001IsExistOrNot(aab001,checkAab001IsExistOrNotSuccess,checkAab001IsExistOrNotFail);
    	}
    }
    function checkAab001IsExistOrNotSuccess(response)
    {
    	var s=response.data;
    	if(s!=null)
    	{
    		document.all.aab001_.value=s;
    		//document.all.aab002.value='100'+s;
    		document.all.aab001Flag.value=1;
    	}
    	else
    	{
    		alert('单位编码已存在，请重新输入');
    		document.all.aab001_.value='';
    		document.all.aab001_.focus();
    	}
    }
   function checkAab001IsExistOrNotFail(response)
   {
   		odin.showErrorMessage(response);
    	document.all.aab001_.value='';
    	document.all.aab001_.focus();
   }
    function query(){}
    function compute(){}
    
   ////////////////////初始化[单位编码]自动生成////////////////////////
    function proAab001(){
    	produceAab001(proAab001Success,proAab001Fail);
    }
    function proAab001newSuccess(response){
    	document.all.aab001_.value=response.data;
    	if(document.all.aab002.value == null || document.all.aab002.value == ""){
    		document.all.aab002.value='100'+response.data;
    	}
    	
    	
    	if(document.all.aab050.value=="")
  	    {
  	       alert("参保日期不能为空");
  	       return false;
  	    }
       if(MDParam.param1=='')
       {
	  	if(checkAae047(null)==false)//校验成立日期
	  		return false;
  	   	if(checkAab030()==false)
  	    	return false;
	  	//if(checkPersonIDCard(null)==false)//身份证号码
	  	    //return false;
       }
    	if(checkAe52()==false)
    		return false;
  	    odin.ext.getCmp('ab02').stopEditing();
  	    odin.ext.getCmp('ae52').stopEditing();  
  	    odin.getGridJsonData("ab02"); 
  	    odin.getGridJsonData("ae52");
  	    var aab001=document.all.aab001_.value;
  	    if(aab001==''||aab001==null)
  	    	getAab001();
  	    else
  	    {
         var aab002=document.all.aab002.value;
         if(aab002==''||aab002==null)
  	    	getAab002();
  	     else
    		produceAaz001(getAaz001Succ,getAaz001Fail);
    		//odin.submit(document.InsureRegForm,saveSuccess,saveFail);
  	    }
    }
    function proAab001Success(response){
    	document.all.aab001_.value=response.data;
    	//document.all.aab002.value='100'+response.data;
    }
    
    function proAab001Fail(response){
    	
    }
    
    ////////////////////检测[单位编码]是否重复////////////////////////
    function chkAab001(){
    	var aab001=document.all.aab001_.value;
    	if(aab001!=null&aab001!=''){
	       if(!IsNumeric(aab001)){
	             alert("单位编码为数字，请重新输入");
	             document.all.aab001_.value="";
	             return false;
	        }
	    	chkproAab001(aab001,chkproAab001Success,chkproAab001Fail);
    	}
    }
    
    function chkproAab001Success(response){
    	var s=response.data;
    	alert(s);
    	return s;
    }
    
    function chkproAab001Fail(){
    	//return null;
    }
    
    function check(){
    	var aab004=document.all.aab004_.value;
    	if(aab004){
    	var test=new Array();
    	test.push(aab004);
    		var rs=window.showModalDialog(contextPath+"/pages/zxtxInterface/Zxtx.jsp?aab004="+aab004,test,"help:no;status:no;dialogWidth:50;dialogHeight:33");
    		    	}
    }	

