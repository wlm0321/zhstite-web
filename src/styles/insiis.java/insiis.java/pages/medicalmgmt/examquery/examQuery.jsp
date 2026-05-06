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
<tags:SysParam />
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<script type="text/javascript" src="examQuery.js"></script>
<script type="text/javascript" src="getPersonnelBasicInfoStub.js"></script>
<script type="text/javascript" src="getPersonnelPropertyStub.js"></script>
<script type="text/javascript" src="getRescueObjectStub.js"></script>

<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>
<tags:BasicExcelReadAndExp/>
<tags:ShortcutKey/>
 
<odin:tab id="tab" width="100%" height="770" tabchange="change">
   <odin:tabModel>
       <odin:tabItem title="基本信息" id="tab1"></odin:tabItem>
       <odin:tabItem title="待遇享受明细" id="tab2"></odin:tabItem>
       <odin:tabItem title="体检账户明细" id="tab3" ></odin:tabItem>
       <odin:tabItem title="体检报销明细" id="tab4" isLast="true"></odin:tabItem>
   </odin:tabModel>
   <odin:tabCont itemIndex="tab1" className="">
   
   <tags:BasicEmpInfo  onPersonSelected="getPersonnelPropertys"  onPersonCleared="qingKong"/>
        <div id="basicinfo">
			<table border="0" id="myform2" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <odin:tabLayOut />
			   <tr>
					<odin:textEdit property="aae135" label="证件号码" maxlength="18" readonly="true"
						 />
					<odin:textEdit property="aac003" label="姓名" maxlength="50" readonly="true"
						 />
					<odin:select property="aaa029" label="证件类型"  readonly="true"  size="24"
						 codeType="AAA029" />
				</tr>
				<tr>
					<odin:select property="aac004" label="性别"  readonly="true"  size="24"
						codeType="AAC004" />
					<odin:dateEdit property="aac006_str" label="出生日期"  size="24"  readonly="true"/> 
					<odin:select property="aac005" label="民族"  readonly="true"   size="24"
						 codeType="AAC005" />
				</tr>
				<tr>
					<odin:select property="aac009" label="户口性质"  size="24"  readonly="true"
						 codeType="AAC009" />
					<odin:textEdit property="aac010" label="户口所在地" maxlength="100" readonly="true"/>
					<odin:select property="aac011" label="文化程度"  size="24" codeType="AAC011" readonly="true"/>
				</tr>
				<tr>
					<odin:dateEdit property="aac007_str" label="参加工作日期"  readonly="true"  size="24" />
					<odin:select property="aae147" label="本人定居生活地" codeType="AAE147" readonly="true"  size="24"/>
					<odin:select property="aac012" label="个人身份"   size="24" readonly="true" codeType="AAC012" />
				</tr>
				<tr>
				<odin:select property="aab301" label="所属行政区代码" codeType="AAB301" readonly="true"  size="24"
						 />
					<odin:select property="eab009" label="所属镇/街道" codeType="EAB009" readonly="true"  size="24" />
					<odin:select property="eab030" label="所属社区/村" codeType="EAB030" readonly="true"  size="24" />
				
				</tr>
				<tr>
					<odin:select property="aac014" label="专业技术职务" codeType="AAC014" readonly="true"  size="24" />
					<odin:select property="aac015" label="国家职业资格等级" codeType="AAC015" readonly="true"  size="24" />
					<odin:select property="aac020" label="行政职务(级别)" codeType="AAC020" readonly="true"  size="24" />
				</tr>
				<tr>
					<odin:select property="aac017" label="婚姻状况" codeType="AAC017" readonly="true"  size="24"/>
					<odin:textEdit property="aab401" label="户籍证明编号" maxlength="20" readonly="true"/>
					<td colspan="2" align="center">
						<table>
							<tr>
								<odin:textEdit property="aae005_1" label="联系电话(固话)"
								               size="6" maxlength="4" value="0573"   readonly="true"  />
								<td nowrap>-</td>
								<odin:numberEdit property="aae005_2" maxlength="8" size="14"  readonly="true"  />
							</tr>
						</table>
					</td>
				</tr>
				<tr>
					<odin:numberEdit property="eac101" label="手机" maxlength="11" readonly="true"/>
					<odin:textEdit property="aae007" label="邮政编码" maxlength="6" readonly="true"/>
					<odin:textEdit property="eac149" label="社会保障卡号" maxlength="20" readonly="true"/>
				</tr>
				<tr>
					<odin:textEdit property="aae159" label="联系电子邮箱" readonly="true"/>
					<odin:textEdit property="aae006" label="地址" maxlength="100" size="" readonly="true"
						colspan="4" />
				</tr>
				<tr>
					<odin:select property="hkc326" label="救助对象" codeType="HKC326" readonly="true" onchange="getHkc327"></odin:select>
			  		<odin:select property="hkc327" label="救助具体对象" codeType="HKC327" readonly="true"></odin:select>
			  		<odin:textEdit property="aac001_old" label="人员内码" maxlength="20" readonly="true" />
				</tr>
				<tr>
				   <odin:select property="akc058" label="人员异常标志"  readonly="true" codeType="AKC058" />
				</tr>
				<tr>
					<odin:textarea property="aae013" label="备注" rows="4" colspan="8" readonly="true"/>
				</tr>
			</table>
		</div>
        <div id="specificinfo">
			<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <odin:tabLayOut />
			   <tr>
					<odin:select property="eac145" label="双缴双保标识" codeType="EAC145"  size="24"
						readonly="true"  />
					<odin:select property="eac125" label="农婚知青标识" codeType="EAC125"  size="24"
						readonly="true"  />
					<odin:select property="eac146" label="协议参保标识" codeType="EAC146"  size="24"
						readonly="true"  />
				</tr>
				<tr>
					<odin:select property="eac147" label="征地人员标识" codeType="EAC147"  size="24"
						readonly="true"  />
					<odin:select property="aaa154" label="荣誉级别" codeType="AAA154"  size="24"
						readonly="true"  />
					<odin:textEdit property="aac054_str" label="荣誉年月" 
						readonly="true"  />
				</tr>
				<tr>
					<odin:select property="eac148" label="居保标识" codeType="EAC148"  size="24"
						readonly="true"  />
					<odin:select property="aac019" label="特殊工种" codeType="AAC019"  size="24"
						readonly="true"  />
					<odin:textEdit property="eac065" label="特殊工种月数" maxlength="2"   
						readonly="true"  />
				</tr>
				<tr>
						<odin:select property="akc021_str" label="医疗人员类别" codeType="AKC021"  size="24"
						readonly="true" />
					<odin:select property="aaa152" label="军转级别" codeType="AAA152"  size="24"
						readonly="true" />
					<odin:textEdit property="aac022" label="军龄" readonly="true"
						 />
				</tr>
				<tr>
					<odin:select property="eac144" label="减免人员标识" codeType="EAC144"  size="24"
						readonly="true"  />
					<odin:select property="eac075" label="公务员标记" codeType="EAC075"  size="24"
						readonly="true"  />
					<odin:select property="eac089" label="从业状态" codeType="EAC089"  size="24"
						readonly="true" />
				</tr>
				<tr>
					<odin:select property="eac077" label="二乙" codeType="EAC077"  size="24"
						readonly="true"  />
					<odin:select property="eac078" label="建国前老工人" codeType="EAC078"  size="24"
						readonly="true" />
					<odin:select property="aac085" label="原工商业者" codeType="AAC085"  size="24"
						readonly="true"  />
				</tr>			   			   			   		      		   
			</table>
		</div>
		  <odin:hidden property="akc021"/>
		<odin:groupBoxNew contentEl="basicinfo" property="mygroupBox1" title="人员基本信息" collapsible="true"></odin:groupBoxNew>
		<odin:groupBoxNew contentEl="specificinfo" property="mygroupBox2" title="人员特殊属性信息" collapsible="true"></odin:groupBoxNew>
		
	
        <table><tr><td><div id="gridDiv_grid1"></div></td></tr></table>
   </odin:tabCont>
   
   <odin:tabCont itemIndex="tab2" className="">
        <odin:gridSelectColJs name="aab301" codeType="aab301"/>
		<odin:gridSelectColJs name="eab009" codeType="eab009"/>
		<odin:gridSelectColJs name="aae140" codeType="aae140"/>
		<odin:gridSelectColJs name="aae040" codeType="aae040"/>
		<odin:gridSelectColJs name="aae050" codeType="aae050"/>
		<odin:gridSelectColJs name="aae053" codeType="aae053"/>
		<odin:gridSelectColJs name="aae054" codeType="aae054"/>
		<odin:gridSelectColJs name="aae055" codeType="aae055"/>
		<odin:editgrid property="kc74" title="体检待遇信息" url="/common/pageQueryAction.do?method=query" topBarId="myToolBar" autoFill="false" width="780" height="360" >
			<odin:gridJsonDataModel >
			   	<odin:gridDataCol name="aae001"/>
			   	<odin:gridDataCol name="aab301"/>
			   	<odin:gridDataCol name="eab009"/>
			   	<odin:gridDataCol name="aae140"/>
			   	<odin:gridDataCol name="aae040"/>
			   	<odin:gridDataCol name="aae050"/>
			   	<odin:gridDataCol name="aae053"/>
			   	<odin:gridDataCol name="aae054"/>
			   	<odin:gridDataCol name="aae055"/>
			   	<odin:gridDataCol name="aae013" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
			    <odin:gridRowNumColumn />
			  	<odin:gridColumn  header="体检年度" dataIndex="aae001" hidden="true" />
			  	<odin:gridColumn  header="户籍所属区县" dataIndex="aab301" editor="select" edited="false" width="80" />
			  	<odin:gridColumn  header="户籍所属镇街道" dataIndex="eab009" editor="select" edited="false" width="100" />
			  	<odin:gridColumn  header="险种类型" dataIndex="aae140" editor="select" edited="false" width="80" />
			  	<odin:gridColumn  header="体检对象" dataIndex="aae040" editor="select" edited="false" width="80" />
			  	<odin:gridColumn  header="年龄段" dataIndex="aae050" editor="select" edited="false" width="120" />
			  	<odin:gridColumn  header="是否事业中人" dataIndex="aae053" editor="select" edited="false" width="80" />
			  	<odin:gridColumn  header="是否事业老人" dataIndex="aae054" editor="select" edited="false" width="80" />
			  	<odin:gridColumn  header="是否省属单位" dataIndex="aae055" editor="select" edited="false" width="80" />
			  	<odin:gridColumn  header="备注" dataIndex="aae013" editor="text" edited="false" width="100" isLast="true" />
			</odin:gridColumnModel>
				<odin:gridJsonData>
					{
				 		data:[]	
					}
				</odin:gridJsonData>
		</odin:editgrid>   
   </odin:tabCont>
   <odin:tabCont itemIndex="tab3" className="">
      <br>
      <odin:groupBox title="账户信息">
			<table>
			   <tr>
			     <td width="24%" align="right">
			       <font size="2" color="red">&nbsp;&nbsp;&nbsp;账户余额:</font><label id="citymoney" ></label>
			     </td>
			   </tr>
			</table>
	  </odin:groupBox> 
      <odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
	   <odin:gridSelectColJs name="aaa127" codeType="AAA127" ></odin:gridSelectColJs>
	   
	   <iframe frameborder='0' id="iframe" width='100%' height='450'></iframe>
   </odin:tabCont>
   
   <odin:tabCont itemIndex="tab4" className="">
       <odin:groupBox title="查询条件">
			<table border="0" id="myform1" align="center" width="98%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <odin:textEdit property="aae001" label="年度" maxlength="8" size="16"/> 
			     <td colspan="3">
			        <table align="center">
			           <tr>
			              <odin:dateEdit property="ake010beg" label="结算时间"  onchange="changeAae010beg(this)" size="10"/>
			              <td>----</td>
			              <odin:dateEdit property="ake010end" size="10" onchange="changeAae010end(this)"/>
			           </tr>
			        </table>
			     </td>
			     </tr>
			     <tr>
	               <odin:select property="aae140" label="险种类型"  codeType="AAE140" filter="aaa102 in ('20','25')" size="15"/>
			       <td > <odin:select property="aka0771" label="退费标志"  codeType="AKA077" size="15"/></td>		      
			       <td align="right"><odin:button text="查询"  handler="getMedicalAccountInfoByCondition"/></td>  
			   </tr> 
			   
			</table>
	    </odin:groupBox>    
        <table><tr><td><div id="gridDiv_grid2"></div></td></tr></table>
   </odin:tabCont>
   
</odin:tab>	

<odin:gridSelectColJs name="aka077" codeType="AKA077" ></odin:gridSelectColJs>	
<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae052" codeType="AAE052" ></odin:gridSelectColJs>
	<odin:toolBar property="myToolBar1">
		<odin:fill></odin:fill>
		<odin:buttonForToolBar text="导出报销记录EXCEL" handler="expPersonInfo"></odin:buttonForToolBar> 				
		<odin:separator />
		<odin:buttonForToolBar  text=""  isLast="true"/>
	</odin:toolBar>				
<odin:gridWithPagingTool property="kc77" applyTo="gridDiv_grid2" topToolBar="myToolBar1" autoFill="false" title="人员体检结算信息" pageSize="200" 
      url="/common/pageQueryAction.do?method=query" width="785" height="400" isFirstLoadData="true" forceNoScroll="false">
<odin:gridJsonDataModel>
  	<odin:gridDataCol name="aka077"/>
  	<odin:gridDataCol name="aae140"/>
	<odin:gridDataCol name="aae044"/>
 	<odin:gridDataCol name="akb020"/>
    <odin:gridDataCol name="akc194"/>
  	<odin:gridDataCol name="ake007"/> 
  	<odin:gridDataCol name="aae052"/>
  	<odin:gridDataCol name="aae019" type="float"/>
  	<odin:gridDataCol name="akc190"/>
   	<odin:gridDataCol name="aae001"/>
  	<odin:gridDataCol name="aae013"/>
  	<odin:gridDataCol name="aae011"/>
  	<odin:gridDataCol name="aaz216"/> 
  	<odin:gridDataCol name="aaz285" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header=" " width="40" dataIndex="aka077" editor="select" edited="false"/>
  <odin:gridColumn  header="险种类型" width="80" dataIndex="aae140" edited="false" editor="select"/>
  <odin:gridColumn  header="体检医院" width="160" dataIndex="aae044" edited="false"/>
  <odin:gridColumn  header="医院编码" width="80" dataIndex="akb020" edited="false"/>
  <odin:gridColumn  header="结算时间" width="120" dataIndex="akc194" edited="false"/>
  <odin:gridColumn  header="体检日期" width="80" dataIndex="ake007" edited="false"/>
  <odin:gridColumn  header="体检标准" width="80" dataIndex="aae052" editor="select" edited="false"/>
  <odin:gridColumn  header="体检费用" width="80" dataIndex="aae019" edited="false"/>
  <odin:gridColumn  header="体检号" width="80" dataIndex="akc190" edited="false"/>
  <odin:gridColumn  header="体检年度" width="80" dataIndex="aae001" edited="false"/>
  <odin:gridColumn  header="备注" width="100" dataIndex="aae013" edited="false"/>
  <odin:gridColumn  header="经办人" width="80" dataIndex="aae011" edited="false"/>
  <odin:gridColumn  header="结算流水号" width="80" dataIndex="aaz216" edited="true" editor="text" renderer="copyAaz216"/> 
  <odin:gridColumn  header="原结算流水号" width="80" dataIndex="aaz285" edited="true" editor="text" renderer="copyAaz285" isLast="true"/> 
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:gridWithPagingTool>

</odin:base>
<script>
	Ext.onReady(function(){
	
	 var date =SysParam.sysdate	;
	     document.all.ake010end.value=date.format('Y-m-d')	; 
		 document.all.ake010beg.value=date.format('Y')+"-01-01"	;
	    Ext.getCmp('mygroupBox2').show();
	    Ext.getCmp('mygroupBox1').show();
	    
	});
    function qingKong()
			  {
			      odin.reset();     
			  }
</script>
</body>
</html>
<tags:SysCalControl/>
<tags:SysParam/>

