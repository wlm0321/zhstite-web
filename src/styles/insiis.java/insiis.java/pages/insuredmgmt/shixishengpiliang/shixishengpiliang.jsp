<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>实习生老人工伤批量</title>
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
<script type="text/javascript" src="shixishengpiliang.js"></script>
<script type="text/javascript" src="findOrgInsInfoStub.js"></script>
<script type="text/javascript" src="getab02InfoStub.js"></script>
<script type="text/javascript" src="getBaseInfoStub.js"></script>
<script type="text/javascript" src="checkpiliangStub.js"></script>

<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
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
<odin:form action="/com/insigma/siis/local/module/insuredmgmt/shixishenglaorengpiliang/SaveAction.do?method=save" method="post">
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
			<odin:groupBox title="变动信息">
	          <table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">			   		   
	                <tr>
	                <odin:select property="aac050" label="人员参保变更类型" codeType="AAC050" value='01' editor="false"  filter="(aaa102 in('01','02','03','04','20','21'))"   required="true" />  
		           		<odin:select property="aac012" value='21' label="个人身份"  editor="false"  codeType="AAC012" required="true" />
		            <odin:numberEdit  property="aic020"  label="申报缴费基数"   required="true" readonly="true"/>
		            </tr>
	                 <tr>
	                <odin:dateEdit property="aae035" label="变更年月" format="Ym"  readonly="true" maxlength="6" />
	              		 <odin:select property="eac070" label="人员状态"  editor="false"  codeType="EAC070" value="0" filter="(aaa102 in('0','2','4'))" readonly="false" value="0"/>
	                <odin:textEdit property="aae013" label="备注" />
	                </tr>			     		   
	                
	   	            <odin:hidden property="aac006"/> 
	       	        <odin:hidden property="aae135"/> 
	   	            <odin:hidden property="eac001"/> 
	   	            <odin:hidden property="flag"/> 
	   	            <odin:hidden property="list2data"/> 
	   	            <odin:hidden property="aa01data"/> 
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
			<odin:groupBox title="盘片导入(盘片格式<序号> <身份证> <姓名> <参保身份> <户籍> <参保年月> <用户性质> <变动原因>)">
				<table border="0" id="yw2" align="center" width="100%"  cellpadding="0" cellspacing="0">
				   <tr>
				     <td><input type="file" id="upfile" name="upfile" size="70" onchange="excuteExcel()"/></td>
				   </tr>			    		   
				</table>
			</odin:groupBox>
        </td>
       </tr>       
</table>

<odin:editgrid property="ac01" topBarId="myToolBar1"  title="参保人员列表(用工性质 2:城镇合同制职工 3:农村合同制工人 )" width="780" height="350" autoFill="false" >
<odin:gridJsonDataModel>
  <odin:gridDataCol name="check" />
  <odin:gridDataCol name="num" />
  <odin:gridDataCol name="aae135" />  
  <odin:gridDataCol name="aac003"/>
  <odin:gridDataCol name="eac066"/>
  <odin:gridDataCol name="aac009"/>
 <odin:gridDataCol name="alerttime"/>
  <odin:gridDataCol name="aae160"/>
  <odin:gridDataCol name="aac013"/> 
  <odin:gridDataCol name="error" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="selectall" gridName="ac01"  dataIndex="check" width="30" editor="checkbox" edited="true"/>
  <odin:gridColumn  id="yes" header="序号"  dataIndex="num" width="50"/>
  <odin:gridColumn  header="身份证号" dataIndex="aae135" width="150" edited="false" />
  <odin:gridColumn  header="姓名"  dataIndex="aac003" width="60" edited="false"/>
  <odin:gridColumn  header="参保身份"  dataIndex="eac066" width="60" editor="select" codeType="EAC066" edited="false"/>
  <odin:gridColumn  header="户籍" dataIndex="aac009" width="50" editor="select" codeType="AAC009" edited="false"/> 
  <odin:gridColumn  header="参保年月" dataIndex="alerttime" width="80" edited="false"/>
  <odin:gridColumn  header="变动原因"  dataIndex="aae160" width="60" editor="select" codeType="AAE160" edited="false"/>
  <odin:gridColumn  header="用工性质" dataIndex="aac013" width="80" editor="select" codeType="AAC013" edited="false"/>
  <odin:gridColumn  header="错误信息" dataIndex="error" isLast="true" width="500" edited="false"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]       
    }
</odin:gridJsonData>		
</odin:editgrid>
<odin:gridSelectColJs name="aae160" codeType="AAE160" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac066" codeType="EAC066" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab033" codeType="AAB033" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac066" codeType="EAC066" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac004" codeType="AAC004" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac009" codeType="AAC009" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac013" codeType="AAC013" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ezd001" codeType="EZD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ead001" codeType="EAD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac086" codeType="EAC086" ></odin:gridSelectColJs>



<odin:editgrid property="list2" applyTo="div_ab02" width="784" height="110"  autoFill="false"  title="可参保的险种" >
<odin:gridJsonDataModel>
      <odin:gridDataCol name="check" />
	  <odin:gridDataCol name="aae140" />
	  <odin:gridDataCol name="aaa027" />
	  <odin:gridDataCol name="aab033" />
	  <odin:gridDataCol name="aaz289" />
	  <odin:gridDataCol name="ezd001" />
	  <odin:gridDataCol name="eac086" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridColumn  header="selectall" gridName="list2"  dataIndex="check" width="30" editor="checkbox" edited="true"/>
	  <odin:gridColumn   id="yes" header="险种类型" width="100" dataIndex="aae140"  editor="select" codeType="AAE140" edited="false"/>
	  <odin:gridColumn   header="统筹区编码" width="70" dataIndex="aaa027" edited="false"/>
	  <odin:gridColumn   header="征收方式" dataIndex="aab033"  width="80" editor="select" codeType="AAB033" edited="false"/>	
	  <odin:gridColumn   header="征缴费率" width="250" dataIndex="aaz289"  editor="false" editor="select" codeType="AAZ289" edited="false" /> 
	  <odin:gridColumn   header="特殊标志" width="80" dataIndex="ezd001" editor="select" codeType="EZD001" edited="false"/>
	  <odin:gridColumn   header="是否建账" width="70" dataIndex="eac086" editor="select" codeType="EAC086" edited="true" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>
<odin:hidden property="assistanceflag" value="0"/>
</odin:form>

</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

