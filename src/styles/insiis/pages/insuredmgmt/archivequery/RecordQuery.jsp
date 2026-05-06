<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<%
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
%>

<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<script type="text/javascript" src="getPeopleArchiveQueryStub.js"></script>
<script type="text/javascript" src="getPeopleInsuranceInfoStub.js"></script>
<script type="text/javascript" src="recordQuery.js"></script>
<script type="text/javascript" src="getPersonnelShuXingStub.js"></script>
<script type="text/javascript" src="getPersonJbInfoStub.js"></script>
<tags:BasicExcelReadAndExp/>
<tags:ShortcutKey/>
<form name="clearForm">
<odin:tab id="tab" width="100%" height="590" tabchange="change">
   <odin:tabModel>
       <odin:tabItem title="基本信息" id="tab1"></odin:tabItem>
       <odin:tabItem title="操作日志" id="tab2" isLast="true"></odin:tabItem>
   </odin:tabModel>
   <odin:tabCont itemIndex="tab1" className="">
        <tags:BasicEmpInfo onPersonSelected="getPersonnelPropertys" onPersonCleared=""/>
			<div id="basicinfo">
			<table border="0" id="myform2" align="center" width="100%"
				cellpadding="0" cellspacing="0">
				<odin:tabLayOut />
				<tr>
					<odin:hidden property="aac001" />
					<odin:textEdit property="aae135" label="证件号码" maxlength="18" readonly="true"
						required="true" />
					<odin:textEdit property="aac003" label="姓名" maxlength="50" readonly="true"
						required="true" />
					<odin:select property="aaa029" label="证件类型" required="true" readonly="true"
						value="1" codeType="AAA029" />
				</tr>
				<tr>
					<odin:select property="aac004" label="性别" required="true" readonly="true"
						codeType="AAC004" />
					<odin:dateEdit property="aac006_str" label="出生日期" required="true" readonly="true"/>
					<odin:select property="aac005" label="民族" required="true" readonly="true"
						value="01" codeType="AAC005" />
				</tr>
				<tr>
					<odin:select property="aac009" label="户口性质" required="true" readonly="true"
						value="11" codeType="AAC009" />
					<odin:textEdit property="aac010" label="户口所在地" maxlength="100" readonly="true"/>
					<odin:select property="aac011" label="文化程度" codeType="AAC011" readonly="true"/>
				</tr>
				<tr>
					<odin:dateEdit property="aac007_str" label="参加工作日期" required="true" readonly="true"/>
					<odin:select property="aab301" label="所属行政区代码" codeType="AAB301" readonly="true"
						value="330499" />
					<odin:select property="aac012" label="个人身份" required="true" readonly="true"
						value="11" codeType="AAC012" />
				</tr>
				<tr>
					<odin:select property="eab009" label="所属镇/街道" codeType="EAB009" readonly="true"/>
					<odin:select property="eab030" label="所属社区/村" codeType="EAB030" readonly="true"/>
					<odin:select property="aae147" label="本人定居生活地" codeType="AAE147" readonly="true"
						required="true" />
				</tr>
				<tr>
					<odin:select property="aac014" label="专业技术职务" codeType="AAC014" readonly="true"/>
					<odin:select property="aac015" label="国家职业资格等级" codeType="AAC015" readonly="true"/>
					<odin:select property="aac020" label="行政职务(级别)" codeType="AAC020" readonly="true"/>
				</tr>
				<tr>
					<odin:select property="aac017" label="婚姻状况" codeType="AAC017" readonly="true"/>
					<odin:textEdit property="aab401" label="户籍证明编号" maxlength="20" readonly="true"/>
					<odin:numberEdit property="aae005" label="联系电话(固话)" maxlength="13" readonly="true"/>
				</tr>
				<tr>
					<odin:numberEdit property="eac101" label="手机" maxlength="11" readonly="true"/>
					<odin:textEdit property="aae007" label="邮政编码" maxlength="6" readonly="true"/>
				</tr>
				<tr>
					<odin:textEdit property="aae159" label="联系电子邮箱" readonly="true"/>
					<odin:textEdit property="aae006" label="地址" maxlength="100" size="" readonly="true"
						colspan="4" />
				</tr>
				<tr>
					<odin:textarea property="aae013" label="备注" rows="4" colspan="8" readonly="true"/>
				</tr>
			</table>
			</div>
			<div id="specificinfo">
			<table border="0" align="center" width="100%" cellpadding="0"
				cellspacing="0">
				<odin:tabLayOut />
				<tr>
					<odin:select property="eac145" label="双缴双保标识" codeType="EAC145"
						readonly="true" value="0" />
					<odin:select property="eac125" label="农婚知青标识" codeType="EAC125"
						readonly="true" value="0" />
					<odin:select property="eac146" label="协议参保标识" codeType="EAC146"
						readonly="true" value="0" />
				</tr>
				<tr>
					<odin:select property="eac147" label="征地人员标识" codeType="EAC147"
						readonly="true" value="0" />
					<odin:select property="aaa154" label="荣誉级别" codeType="AAA154"
						readonly="true"  />
					<odin:dateEdit property="aac054_str" label="荣誉年月" format="Y-m"
						readonly="true"  />
				</tr>
				<tr>
					<odin:select property="eac148" label="居保标识" codeType="EAC148"
						readonly="true" value="0" />
					<odin:select property="aac019" label="特殊工种" codeType="AAC019"
						readonly="true" value="0" />
					<odin:textEdit property="eac065" label="特殊工种月数" maxlength="2"
						readonly="true" value="0" />
				</tr>
				<tr>
					<odin:select property="akc021" label="医疗人员类别" codeType="AKC021"
						readonly="true"  />
					<odin:select property="aaa152" label="军转级别" codeType="AAA152"
						readonly="true" value="00" />
					<odin:textEdit property="aac022" label="军龄" readonly="true"
						value="0" />
				</tr>
				<tr>
					<odin:select property="eac144" label="减免人员标识" codeType="EAC144"
						readonly="true" value="0" />
					<odin:select property="eac075" label="公务员标记" codeType="EAC075"
						readonly="true" value="0" />
					<odin:select property="eac089" label="从业状态" codeType="EAC089"
						readonly="true" value="0" />
				</tr>
				<tr>

					<odin:select property="eac077" label="二乙" codeType="EAC077"
						readonly="true" value="0" />
					<odin:select property="eac078" label="建国前老工人" codeType="EAC078"
						readonly="true" value="0" />
					<odin:select property="aac085" label="原工商业者" codeType="AAC085"
						readonly="true" value="0" />
				</tr>
				
			</table>
			</div>
			<div id="choose">
	        <table align="center">
	           <tr>   
	              <td><input type="checkbox" name="currentInsure"  onclick="CurrentInsure()"/><font size="2">当前参保缴费情况&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</font></td>    
	              <td><input type="checkbox" name="currentAndHistoryInsure" onclick="CurrentAndHistoryInsure()"/><font size="2">参保险种(含多次中断)信息&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</font></td>
	              <td><input type="checkbox" name="retireInsure" onclick="RetireInsure()"/><font size="2"/>退休险种情况&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</font></td>
	              <td><input type="checkbox" name="allInsure"  onclick="AllInsure()"/><font size="2">全部(包括终止)</font></td>
	           </tr>
	        </table>			
		</div>
		<odin:groupBoxNew contentEl="basicinfo" property="mygroupBox1" title="人员基本信息" collapsible="true"></odin:groupBoxNew>
		<odin:groupBoxNew contentEl="specificinfo" property="mygroupBox2" title="人员特殊属性信息" collapsible="true"></odin:groupBoxNew>
		<odin:groupBoxNew contentEl="choose" property="mygroupBox3" title="险种查询选择信息" collapsible="true"></odin:groupBoxNew>
		
        <table><tr><td><div id="gridDiv_grid1"></div></td></tr></table>
   </odin:tabCont>  
   <odin:tabCont itemIndex="tab2" className="">
      <table><tr><td><div id="gridDiv_grid2"></div></td></tr></table>
   </odin:tabCont> 
</odin:tab>	

<odin:gridSelectColJs name="aaa121" codeType="AAA121" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ezd001" codeType="EZD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac031" codeType="AAC031" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac013" codeType="AAC013" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac066" codeType="EAC066" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ead001" codeType="EAD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac008" codeType="AAC008" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac070" codeType="EAC070" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac086" codeType="EAC086" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab033" codeType="AAB033" ></odin:gridSelectColJs>
<odin:editgrid property="grid1" applyTo="gridDiv_grid1"  width="784" height="184" autoFill="false"><odin:gridJsonDataModel>
	  <odin:gridDataCol name="aae140" />
	  <odin:gridDataCol name="aae030" />
	  <odin:gridDataCol name="aic001" />
	  <odin:gridDataCol name="aac033" />
	  <odin:gridDataCol name="eac070" />
	  <odin:gridDataCol name="aac008" />
	  <odin:gridDataCol name="aab050" />
	  <odin:gridDataCol name="ezd001" />
	  <odin:gridDataCol name="eac086" />
	  <odin:gridDataCol name="aaz159" />
	  <odin:gridDataCol name="eac066" />
	  <odin:gridDataCol name="aac013" />	
	  <odin:gridDataCol name="aaz289" />  	 
	  <odin:gridDataCol name="aab033" />
	  <odin:gridDataCol name="aic020" />  
	  <odin:gridDataCol name="aae003" />	     	  	  
	  <odin:gridDataCol name="aac031" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
	  <odin:gridColumn  header="人员参保关系ID" width="90" dataIndex="aaz159" edited="false"/>
	  <odin:gridColumn   id="yes" header="险种类型" width="90" dataIndex="aae140" editor="select" codeType="AAE140" edited="false"/>
	  <odin:gridColumn   header="本次参保时间" width="90" dataIndex="aae030" editor="date" format="Y-m-d" edited="false"/>
	  <odin:gridColumn   header="视同缴费月数" width="90" dataIndex="aic001"  edited="false" required="true"/>
	  <odin:gridColumn   header="首次参保日期" width="90" dataIndex="aac033"  editor="date"  format="Y-m-d" edited="false"/>
	  <odin:gridColumn   header="享受待遇状态" width="90" dataIndex="eac070"  editor="select" codeType="EAC070" edited="false"/>
	  <odin:gridColumn   header="人员参保状态" width="90" dataIndex="aac008" editor="select" codeType="AAC008" edited="false" />
	  <odin:gridColumn   header="参保日期" width="90" dataIndex="aab050" editor="date" edited="false" format="Y-m-d"/>
	  <odin:gridColumn   header="特殊标志" width="70" dataIndex="ezd001"  editor="select" codeType="EZD001" edited="false"/>
	  <odin:gridColumn   header="是否建账" width="70" dataIndex="eac086" editor="select" codeType="EAC086" edited="false"/>
	  <odin:gridColumn   header="参保身份" width="70" dataIndex="eac066"  editor="select" codeType="EAC066" edited="false"/>
	  <odin:gridColumn   header="用工形式" width="70" dataIndex="aac013"  editor="select" codeType="AAC013" edited="false"/>
	  <odin:gridColumn   header="征缴规则参数类别" width="90" dataIndex="aaz289"  editor="select" codeType="AAZ289" edited="false"/> 
	  <odin:gridColumn   header="征收方式" dataIndex="aab033"  width="70" editor="select" codeType="AAB033" edited="false"/>
	  <odin:gridColumn  header="最近缴费年月" width="80" dataIndex="aae003" />
	  <odin:gridColumn   header="缴费基数" width="70" dataIndex="aic020" />
	  <odin:gridColumn   header="缴费状态" width="70" dataIndex="aac031" editor="select" codeType="AAC031" edited="false" isLast="true" />
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>	
		
		
		
     
   
  
<odin:editgrid property="grid2" applyTo="gridDiv_grid2"  width="786" height="556" autoFill="false"  rowDbClick="getChangeInfo">
<odin:gridJsonDataModel>
	  <odin:gridDataCol name="aae002"/>
	  <odin:gridDataCol name="aae284"/> 
	  <odin:gridDataCol name="aae217"/>
	  <odin:gridDataCol name="aae218"/> 
	  <odin:gridDataCol name="aaa121"/> 
	  <odin:gridDataCol name="change"/>
	  <odin:gridDataCol name="changeFlag"/>
	  <odin:gridDataCol name="archiveFlag"/>
	  <odin:gridDataCol name="aae011"/> 
	  <odin:gridDataCol name="opseno"/>
	  <odin:gridDataCol name="aaz002"/>     
	  <odin:gridDataCol name="aae014" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridRowNumColumn />
	  <odin:gridColumn  id="yes" header="业务年月" width="80" edited="false" dataIndex="aae002" />
	  <odin:gridColumn  header="业务所属时间" hidden="true" width="80" dataIndex="aae284" edited="false"/>
	  <odin:gridColumn  header="开始时间" width="130" dataIndex="aae217"  edited="false"/>
	  <odin:gridColumn  header="审核时间" width="130" dataIndex="aae218"  edited="false"/>
	  <odin:gridColumn  header="业务类型" width="150" dataIndex="aaa121" codeType="AAA121"  editor="select" edited="false"  edited="false"/>
	  <odin:gridColumn  header="变动信息" width="100" dataIndex="change" renderer="changeToUrl" />
	  <odin:gridColumn  header="参保信息变动标志" hidden="true" width="20"  dataIndex="changeFlag" />
	  <odin:gridColumn  header="基本信息变动标志" hidden="true" width="20"  dataIndex="archiveFlag" />
	  <odin:gridColumn  header="属性变动标志" hidden="true" width="20"  dataIndex="propertyFlag" />
	  <odin:gridColumn  header="经办人" width="90" dataIndex="aae011" edited="false"/>
	  <odin:gridColumn  header="操作日志ID" width="100" hidden="true"  dataIndex="opseno" edited="false"/>
	  <odin:gridColumn  header="业务ID" width="100" hidden="true"   dataIndex="aaz002"  edited="false"/>
	  <odin:gridColumn  header="审核人" width="90" dataIndex="aae014"  edited="false" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>

</form>
</odin:base>
<script>
	Ext.onReady(function(){
	    Ext.getCmp('mygroupBox2').show();
	    Ext.getCmp('mygroupBox1').collapse();
	});
</script>
</body>
</html>
<tags:SysCalControl/>

