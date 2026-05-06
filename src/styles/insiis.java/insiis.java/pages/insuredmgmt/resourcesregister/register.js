
function getMessSucc(response)
{

		
		document.all.djbj.value=response.data.djbj;
		if(response.data.djbj=="1")
		{		
			alert("该人员已登记！");
		}
		else if(response.data.djbj=="2")
		{		
			alert("该人员审核被驳回，请重新登记！");
		}
		document.all.bh1.value=response.data.bh1;
		document.all.bh2.value=response.data.bh2;
		
		var aac001=response.data.bh1+response.data.bh2;
		document.all.aac001.value=aac001;
		document.all.aac003.value=response.data.aac003;
		
		document.all.aac002.value=response.data.aac002;
		document.all.hh.value=response.data.hh;
		document.all.bc0319.value=response.data.bc0319;
		document.all.aae006_jy.value=response.data.aae006_jy;
		document.all.aae006.value=response.data.aae006;
		document.all.aac010.value=response.data.aac010;
		if(response.data.aac006==''||response.data.aac006==null)
		{
			var aac002=response.data.aac002.value;
			aac002_1=aac002.toString();
			var aac006_str=aac002_1.substring(0,4)+'-'+aac002_1.substring(4,6)+'-'+aac002_1.substring(6,8);
			document.aac006_str.value=aac006_str;
		}
		else
		{
			var aac006=response.data.aac006;
			
			document.all.aac006.value=response.data.aac006;
			var aac006_1=aac006.toString();
			var aac006_str=aac006_1.substring(0,4)+'-'+aac006_1.substring(4,6)+'-'+aac006_1.substring(6,8);
			document.all.aac006_str.value=aac006_str;
		}
		if(response.data.aae005!=''||response.data.aae005!=null)
		{
			var aae005=response.data.aae005;
			if(aae005.length<5&&aae005!=''&&aae005!=null)
			{
				document.all.aae005_1.value=aae005;
			}
			else if(aae005.length==11)
			{
				document.all.eac101.values=aae005;
			}
			else if(aae005!=11&&aae005>4)
			{
				
			}
		}
		
		document.all.eac101.value=response.data.eac101;
		document.all.bc0322.value=response.data.bc0322;
		document.all.aca111.value=response.data.aca111;
		document.all.bcc03z.value=response.data.bcc03z;		
		document.all.acc06j.value=response.data.acc06j;
		document.all.aab004.value=response.data.aab004;
		document.all.aae044.value=response.data.aae044;
		document.all.adc310.value=response.data.adc310;
		document.all.bc0933.value=response.data.bc0933;
		
		if(response.data.sqmcbdc=='1')
		{
			if(confirm("请将此人信息同时录入省全民参保登记系统！"))
			{
				document.all.sqmcbdc.value=response.data.sqmcbdc;
				document.all.dcdj.value=response.data.dcdj;
			}
			else
			{
				cancel();
			}
		}
		if(response.data.aac012!=null&&response.data.aac012!="")
		{
			odin.setSelectValue('aac012',response.data.aac012);
		}
		if(response.data.aab301!=null&&response.data.aab301!="")
		{
			odin.setSelectValue('aab301',response.data.aab301);
		}
		if(response.data.eab009!=null&&response.data.eab009!="")
		{
			odin.setSelectValue('eab009',response.data.eab009);
		}
		if(response.data.eab030!=null&&response.data.eab030!="")
		{
			odin.setSelectValue('eab030',response.data.eab030);
		}
		if(response.data.aac015!=null&&response.data.aac015!="")
		{
			odin.setSelectValue('aac015',response.data.aac015);	
		}
		if(response.data.aac014!=null&&response.data.aac014!="")
		{
			odin.setSelectValue('aac014',response.data.aac014);	
		}
		if(response.data.adc111!=null&&response.data.adc111!="")
		{
			odin.setSelectValue('adc111',response.data.adc111);
		}
		if(response.data.aac009!=null&&response.data.aac009!="")
		{
			odin.setSelectValue('aac009',response.data.aac009);
		}
		if(response.data.aac011!=null&&response.data.aac011!="")
		{
			odin.setSelectValue('aac011',response.data.aac011);
		}	
		if(response.data.aab019!=null&&response.data.aab019!="")
		{
			odin.setSelectValue('aab019',response.data.aab019);	
		}
		if(response.data.bccb06!=null&&response.data.bccb06!="")
		{
			odin.setSelectValue('bccb06',response.data.bccb06);
		}	
		if(response.data.acc002!=null&&response.data.acc002!="")
		{
			odin.setSelectValue('acc002',response.data.acc002);	
		}	
		if(response.data.aab022!=null&&response.data.aab022!="")
		{	
			odin.setSelectValue('aab022',response.data.aab022);	
		}
		if(response.data.wdwjy!=null&&response.data.wdwjy!="")
		{
			odin.setSelectValue('wdwjy',response.data.wdwjy);
		}	
		if(response.data.aac048!=null&&response.data.aac048!="")
		{	
			odin.setSelectValue('aac048',response.data.aac048);	
		}
		if(response.data.ajc093!=null&&response.data.ajc093!="")
		{
			odin.setSelectValue('ajc093',response.data.ajc093);	
		}
		if(response.data.syflag!=null&&response.data.syflag!="")
		{
			odin.setSelectValue('syflag',response.data.syflag);
		}		
		if(response.data.adc310!=null&&response.data.adc310!="")
		{	
			odin.setSelectValue('adc310',response.data.adc310);	
		}	
		if(response.data.aae100!=null&&response.data.aae100!="")
		{	
			odin.setSelectValue('aae100',response.data.aae100);	
		}	
		if(response.data.bae022!=null&&response.data.bae022!="")
		{	
			odin.setSelectValue('bae022',response.data.bae022);
		}		
		if(response.data.aac004!=null&&response.data.aac004!="")
		{	
			odin.setSelectValue('aac004',response.data.aac004);
		}	
		if(response.data.aac005!=null&&response.data.aac005!="")
		{
			odin.setSelectValue('aac005',response.data.aac005);
		}	
		if(response.data.ylcbqk!=null&&response.data.ylcbqk!="")
		{
			odin.setSelectValue('ylcbqk',response.data.ylcbqk);	
		}
		if(response.data.ybcbqk!=null&&response.data.ybcbqk!="")
		{
			odin.setSelectValue('ybcbqk',response.data.ybcbqk);
		}	
		if(response.data.shcbqk!=null&&response.data.shcbqk!="")
		{
			odin.setSelectValue('shcbqk',response.data.shcbqk);	
		}
		if(response.data.gscbqk!=null&&response.data.gscbqk!="")
		{
			odin.setSelectValue('gscbqk',response.data.gscbqk);
		}	
		if(response.data.sycbqk!=null&&response.data.sycbqk!="")
		{
			odin.setSelectValue('sycbqk',response.data.sycbqk);
		}	
		if(response.data.wcbyy!=null&&response.data.wcbyy!="")
		{
			odin.setSelectValue('wcbyy',response.data.wcbyy);
		}
		//备注
		if(response.data.aae013!=null&&response.data.aae013!="")
		{
			document.all.aae013.value=response.data.aae013;
		}
		
}
//地址联动
function changeEab009()
{
	var aab301=document.all.aab301.value;
	queryArea('EAB009',aab301,getEab009Succ,null)
}
function getEab009Succ(response)
{
	odin.reSetSelectData('eab009',response.data);
	odin.setSelectValue('eab009',response.data[0].key);
	changeEab030();
}
function changeEab030()
{
	var eab009=document.all.eab009.value;
	queryArea('EAB030',eab009,getEab030Succ,null)
}
function getEab030Succ(response)
{
	odin.reSetSelectData('eab030',response.data);
	odin.setSelectValue('eab030',response.data[0].key);
}
//同户籍地址
function sameAddr()
{
	var aac010=document.all.aac010.value;
	if(aac010==''||aac010==null)
	{
		alert("请先输入户籍地址！");
	}
	else
	{
		document.all.aae006.value=aac010;
	}
}
//设置出生日期
function setAac006(){
	var birthday=document.all.aac006_str.value;
	birthday=birthday.replace(/\s|\-/g, "");//去掉所有空格及"-"
	document.all.aac006_str.value=birthday.substring(0, 4) + "-"+ birthday.substring(4,6) +"-"+ birthday.substring(6, 8);
	document.all.aac006.value=birthday;
}

//检查普通电话区号
function IsTel_1(){
	var aae005_1=document.all.aae005_1.value
	var patrn=/^[+]{0,1}(\d){1,4}$/; 
	if (!patrn.exec(aae005_1)) 
	{
		alert("请输入正确的区号！")
		document.all.aae005_1.value="";
		return false;
	}
	 else
	 {
	 	return true;
	 }
	 
}
//检查普通电话
function IsTel_2(){
	var aae005_2=document.all.aae005_2.value;
	var patrn=/^(\d){1,12}$/; 
	var aae005_1=document.all.aae005_1.value;
 	if(aae005_1==null||aae005_1=="")
 	{
 		alert("请先输入区号");	
 		return false;
 	}
	
	 else
	 {
	 	if (!patrn.exec(aae005_2))
		{ 
			alert("请输入正确的电话号码！")
			document.all.aae005_2.value="";
			return false;
		}
		else
		{
			var aae005=aae005_1+"-"+aae005_2;
			document.all.aae005.value=aae005;
	 		return true;
		}
	 }
}
function mobNumChange()
{
	
	var patrn=/^[1][358][\d]{9}$/;
	var eac101=document.all.eac101.value;
	if(!patrn.test(eac101))
	{
		alert("请输入正确的手机号！");
		document.all.eac101.value='';
		return false;
	}
	else
	{
		return false;
	}
}


function query()
{
	
}
function compute()
{
}
function adc111change()
{
	var adc111=document.all.adc111.value;
	if(adc111=='10')
	{
		odin.setSelectValue('wdwjy','');
		changeDw();
		document.getElementById('wdwxx').style.display='none';
		
	}
	else
	{
		odin.setSelectValue('wdwjy','');
		changeDw();
		document.getElementById('wdwxx').style.display='';
		
	}
}

function save()
{
	var wcbyy=document.all.wcbyy.value;
	if(wcbyy=='10'||wcbyy=='11'||wcbyy=='12'||wcbyy=='10'||wcbyy=='8')
	{
		odin.submit(RegisterForm,saveSucc,saveFail);
	}
	else
	{
		
		var djbj=document.all.djbj.value;
		if(djbj=='1')
		{
			alert("该人员已登记，不允许保存！");
			return false;
		}
		else
		{
			var aac005=document.all.aac005.value;
			if(aac005==''||aac005==null)
			{
				alert("民族不能为空！");
				return	
			}
			var aae006=document.all.aae006.value;
			if(aae006==''||aae006==null)
			{
				alert("常住地址不能为空！");
				return	
			}
			var aac015=document.all.aac015.value;
			if(aac015==''||aac015==null)
			{
				alert("国家职业资格等级不能为空！");
				return	
			}
			var aac014=document.all.aac014.value;
			if(aac014==''||aac014==null)
			{
				alert("专业技术职务不能为空！");
				return	
			}
			var adc111=document.all.adc111.value;
			if(adc111==''||adc111==null)
			{
				alert("就业类型不能为空！");
				return	
			}
			var aac012=document.all.aac012.value;
			if(aac012==''||aac012==null)
			{
				alert("人员身份不能为空！");
				return	
			}
			var aae005_2=document.all.aae005_2.value;
			if(aae005_2===''||aae005_2==null)
			{
				document.all.aae005.value="";
			}
			var aae005=document.all.aae005.value;
			var eac101=document.all.eac101.value;
			if(aae005==''&&eac101=='')
			{
				alert("电话号码和手机号码必须输入一项！");
				document.getElementById("eac101").focus();
				return;
			}
			var aac015=document.all.aac015.value;
			if(aac015!='0'&&aac015!=''&&aac015!=null)
			{
				var aca111=document.all.aca111.value;
				if(aca111==""||aca111==null)
				{
					alert("请输入职业（工种）名称！");
					document.getElementById("aca111").focus();
					return;
				}
			}
		}
			var aac014=document.all.aac014.value;
			if(aac014!='0'&&aac014!=''&&aac014!=null)
			{
				var aca112=document.all.aca112.value;
				if(aca112==""||aca112==null)
				{
					alert("请输入专业技术名称！");
					document.getElementById("aca112").focus();
					return;
				}
			}
			var adc111=document.all.adc111.value;
			var aab019=document.all.aab019.value;
			var aab004=document.all.aab004.value;
			if(adc111=='10')
			{		
				if(aab019==''||aab019==null)
				{
					alert("单位类型不能为空！");
					return;		
				}
				if(aab004==''||aab004==null)
				{
					alert("单位全称不能为空！");
					return;		
				}
				var bccb06=document.all.bccb06.value;
				var acc002=document.all.acc002.value;
				var bcc03z=document.all.bcc03z.value;
				var aab022=document.all.aab022.value;
				if(bccb06==''||bccb06==null)
				{
					alert("就业地区不能为空!");
					return;
				}
				if(acc002==''||acc002==null)
				{
					alert("合同类型不能为空!");
					return;
				}
				if(bcc03z==''||bcc03z==null)
				{
					alert("就业期限不能为空!");
					return;
				}
				if(aab022==''||aab022==null)
				{
					alert("从事行业不能为空!");
					return;
				}
				
			}
			else
			{
				if(((aab019!=''&&aab019!=null)&&(aab004==''||aab004==null))||((aab004!=''&&aab004!=null)&&(aab019==''||aab019==null)))
				{
					alert("单位类型和单位全称必须全部都有,或者全部为空！");
					return;
				}
				
				else if((aab004==''||aab004==null)&&(aab019==''||aab019==null))
				{
					var wdwjy=document.all.wdwjy.value;
					if(wdwjy==''||wdwjy==null)
					{
						alert("单位类型和单位全称都为空时，必须勾选无单位的情况！");
						return;
					}			
				}
				var wdwjy=document.all.wdwjy.value;
				if(wdwjy=='5'||wdwjy=='6')
				{
					var syflag=document.all.syflag.value;

					if(syflag=='1')
					{
						var aae044=document.all.aae044.value;
						if(aae044==''||aae044==null)
						{
							alert("失业登记时间不能为空！");
							return;
						}
					}
					else
					{
						//失业登记时间灰掉不填
					}
					
					var aae100=document.all.aae100.value;
					
					if(aae100=='0')
					{
						var bc0933=document.all.bc0933.value;
						if(bc0933==''||bc0933==null)
						{
							alert("失业登记时间不能为空！");
							return;
						}
					}
					else
					{
						//失业认定时间灰掉不填
					}
				
				}
			}
			
			
			var ylcbqk=document.all.ylcbqk.value;
			var ybcbqk=document.all.ybcbqk.value;
			if((ylcbqk==''||ylcbqk==null||ylcbqk=='12')||(ybcbqk==''||ybcbqk==null||ybcbqk=='10'))
			{
				var wcbyy=document.all.wcbyy.value;
				if(wcbyy==''||wcbyy==null)
				{
					alert("请选择未参保原因!");
					return;
				}
			}
			odin.submit(RegisterForm,saveSucc,saveFail);
	}
		
}

function saveSucc()
{
	alert("保存成功！");
	window.opener=null;
	window.open('','_self');
	window.close();
}
function saveFail(response)
{
	alert(response.data);
}
function cancel()
{
	if(confirm("您确定要关闭本页吗？")){
		window.opener=null;
		window.open('','_self');
		window.close();
	}
}
function clear()
{
	odin.reset();
}

function changeaab301_s()
{
	
}
//自主创业
function changeDw()
{
	var wdw=document.all.wdwjy.value;
	if(wdw=='3')
	{	
		clearIn()
		document.getElementById('zzcy').style.display='';
		document.getElementById('wjy').style.display='none';
		document.getElementById('zmzy').style.display='none';
		

	}
	else if(wdw=='5'||wdw=='6')
	{
		clearIn()
		document.getElementById('zmzy').style.display='none';
		document.getElementById('zzcy').style.display='none';
		document.getElementById('wjy').style.display='';

	}
	else if(wdw=='4')
	{
		clearIn()
		document.getElementById('zmzy').style.display='';
		document.getElementById('zzcy').style.display='none';
		document.getElementById('wjy').style.display='none';
	}
	else
	{
		clearIn()
		document.getElementById('zmzy').style.display='none';
		document.getElementById('zzcy').style.display='none';
		document.getElementById('wjy').style.display='none';
		
	}
}
function clearIn()
{
	document.all.bc0322.value='';
	document.all.bc0319.value='';
	document.all.aae006_jy.value='';
	document.all.aae044.value='';
	document.all.bc0933.value='';
	document.all.acc06j.value='';
	odin.setSelectValue('ajc093','');
	odin.setSelectValue('syflag','');	
	odin.setSelectValue('adc310','');	
	odin.setSelectValue('aae100','');	
	odin.setSelectValue('bae022','');	
	odin.setSelectValue('aac048','');		
	
}



