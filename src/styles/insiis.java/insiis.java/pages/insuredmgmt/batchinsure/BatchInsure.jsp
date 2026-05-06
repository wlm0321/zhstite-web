<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<script type="text/javascript">
	function changeMargin()
	{
	   document.getElementById("org").style.marginTop="0px";
	}
</script>
<script type="text/javascript" src="batchinsure.js"></script>
<script type="text/javascript" src="findOrgInsureInfoStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
<script type="text/javascript" src="checkPersonBatchInsureStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
<tags:ShortcutKey/>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>
	<odin:buttonForToolBar  text="盘片导入(<u>X</u>)"  handler="excuteExcel" />	
	<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<odin:keyMap property="testAddKey2">
	<odin:keyMapItem key="X" alt="true"  fn="excuteExcel" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<odin:form action="/com/insigma/siis/local/module/insuredmgmt/batchinsure/SaveAction.do?method=save" method="post">
<table width="100%">
       <tr>
           <td>
			<odin:groupBox title="单位信息">
				<table border="0" id="org" align="center" width="100%"  cellpadding="0" cellspacing="0">
				   <tr>
	                  <tags:BasicCorpInfoSimple dispWidth="540" selectSuccess="getOrgInsureInfo" selectFailure="orgSearch"/>
				   </tr>			    		   			    		   
				</table>
			</odin:groupBox>
		   </td>	
		</tr>	
        <tr valign="top">
         <td>
			<odin:groupBox title="业务信息">
				<table border="0" id="yw" align="center" width="100%"  cellpadding="0" cellspacing="0">
				   <odin:tabLayOut />
				   <tr>
				     <odin:select property="aac050" label="变动类型" codeType="AAC050"   filter="(aaa102>10 and aaa102<20)"   value="11" required="true"  onchange="filterAae160"/>  
					 <odin:select property="aae160" label="变动原因" filter="(aaa102>=100 and aaa102<=200)"   codeType="AAE160"    required="true"/>
					 <odin:dateEdit property="aae035" label="变动日期"   required="true" onchange="changeTime(this)"/>
				   </tr>	
				   <tr>	
				     <odin:select property="eac066" label="参保身份"    codeType="EAC066"    required="true"/>
				     <odin:select property="eaa035" label="缴费方式"    codeType="EAA035"  value="1"  required="true"/>	
				     <odin:dateEdit property="eaz036" label="补缴年月" onchange="changeEaz036" required="true"  format="Ym"/>		     
				   </tr>		    		   
				</table>
			</odin:groupBox>
        </td>
        </tr>
        <tr valign="top">
            <td>
               <div id="div_ab02"></div>
            </td>
        </tr>      
        <tr valign="top">
         <td>
			<odin:groupBox title="盘片导入(盘片格式<序号> <姓名> <身份证> <参加工作日期> <参保日期> <缴费基数> <用工性质>)">
				<table border="0" id="yw2" align="center" width="100%"  cellpadding="0" cellspacing="0">
				   <tr>
				     <td><input type="file" id="upfile" name="upfile" size="70" onchange="excuteExcel()"/></td>
				   </tr>			    		   
				</table>
			</odin:groupBox>
        </td>
       </tr>       
</table>

<odin:editgrid property="ac01"  title="参保人员列表(用工性质 1:原固定职工 2:城镇合同制职工 3:农村合同制工人 4:临时工 9:其他)" width="780" height="350" autoFill="false" >
<odin:gridJsonDataModel>
  <odin:gridDataCol name="check" />
  <odin:gridDataCol name="num" />
  <odin:gridDataCol name="aac003"/>
  <odin:gridDataCol name="aae135" />   
  <odin:gridDataCol name="aac007"/>
  <odin:gridDataCol name="aae030"/>
  <odin:gridDataCol name="aae180"/>
  <odin:gridDataCol name="aac013"/>
  <odin:gridDataCol name="error" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="selectall" gridName="ac01"  dataIndex="check" width="50" editor="checkbox" edited="false"/>
  <odin:gridColumn  id="yes" header="序号"  dataIndex="num" width="50"/>
  <odin:gridColumn  header="姓名"  dataIndex="aac003" width="80"/>
  <odin:gridColumn  header="身份证号" dataIndex="aae135" width="150"/>
  <odin:gridColumn  header="参加工作日期" dataIndex="aac007" width="100"/>
  <odin:gridColumn  header="参保日期" dataIndex="aae030" width="100"/>
  <odin:gridColumn  header="缴费基数" dataIndex="aae180" width="100"/>
  <odin:gridColumn  header="用工性质" dataIndex="aac013" width="100" editor="select" codeType="AAC013" edited="false"/>
  <odin:gridColumn  header="错误信息" dataIndex="error" isLast="true" width="400"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]       
    }
</odin:gridJsonData>		
</odin:editgrid>

<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab033" codeType="AAB033" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac066" codeType="EAC066" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac004" codeType="AAC004" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac009" codeType="AAC009" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac013" codeType="AAC013" ></odin:gridSelectColJs>

<odin:editgrid property="ab02" applyTo="div_ab02" width="780" height="150" autoFill="false" beforeedit="filterAaz289">
<odin:gridJsonDataModel>
      <odin:gridDataCol name="check"/>
	  <odin:gridDataCol name="aae140"/>
	  <odin:gridDataCol name="aaz289"  /> 
	  <odin:gridDataCol name="aab033"  isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridRowNumColumn />
  	  <odin:gridColumn header="selectall" gridName="ab02"  width="50" dataIndex="check" editor="checkbox" edited="true"   checkBoxClick="checkBoxClick"/>
	  <odin:gridColumn  id="yes" header="险种类型" width="100" dataIndex="aae140" editor="select"  edited="false"/>
	  <odin:gridColumn  header="征缴费率" dataIndex="aaz289" codeType="AAZ289"  editorId="aaz289_filter" edited="true"  editor="select" width="260"/>
	  <odin:gridColumn  header="征收方式" dataIndex="aab033" codeType="AAB033" edited="true" editor="select" width="150" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>
<odin:hidden property="assistanceflag" value="0"/>
</odin:form>
<script>
	Ext.onReady(function(){
		changeMargin();		
		filterAae160();
		insertAae035();
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

