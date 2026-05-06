
function getUnCheckSucc(response)
{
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
		document.all.aac006.value=response.data.aac006;
		document.all.aae005.value=response.data.aae005;
		document.all.eac101.value=response.data.eac101;
		document.all.bc0322.value=response.data.bc0322;
		document.all.aca111.value=response.data.aca111;
		document.all.aca112.value=response.data.aca112;
		document.all.bcc03z.value=response.data.bcc03z;		
		document.all.acc06j.value=response.data.acc06j;
		//document.all.aac012.value=response.data.aac012;
		document.all.aab004.value=response.data.aab004;
		document.all.aae044.value=response.data.aae044;
		document.all.adc310.value=response.data.adc310;
		document.all.bc0933.value=response.data.bc0933;
		document.all.aaz308.value=response.data.aaz308;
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
		if(response.data.aac012!=null&&response.data.aac012!="")
		{		
			odin.setSelectValue('aac012',response.data.aac012);
		}
		//备注
		if(response.data.aae013!=null&&response.data.aae013!="")
		{
			document.all.aae013.value=response.data.aae013;
		}

}
function checkSave()
{
	document.all.aae016.value='1';
	//alert(document.all.aaz308.value)
	odin.submit(CheckForm,checkSucc,checkFail);
}
function checkSucc()
{
	alert("审核成功！");
	window.opener=null;
	window.open('','_self');
	window.close();
}
function checkFail(response)
{
	alert(response.data);
}
function rejectSave()
{
	document.all.aae016.value='2';
	
	odin.submit(CheckForm,rejectSucc,checkFail);
}
function rejectSucc()
{
	alert("审核已驳回!");
	cancel();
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

function query()
{
	
}
function compute()
{
}
function changeaab301_s()
{
	
}
//自主创业
function changeDw()
{
	
}
//是否失业登记
function changeSy()
{
	
}

