<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ page import="com.lbs.leaf.cp.util.SysUtil" %>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<script type="text/javascript" src="retrivePersonStub.js"></script>
<script type="text/javascript" src="BenefitAdjustPause.js"></script>
<script type="text/javascript" src="searchStreetStub.js"></script>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>失业金补发暂停</title> 
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/unemploymentmgmt/benefitadjustpause/SaveAction.do?method=save" method="post">
<tags:ShortcutKey/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="查询(<U>Q</U>)"  handler="retrivePersonInfo" iconCls="iconToolBarBtnQuery"/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<br><table><tr><td height="8"></td></tr></table>
<tags:SysParam/>
<odin:hidden property="gridAac001Data"/>
<odin:hidden property="eab037"/>  
</odin:form>
<table>

 
<tr>
  <td>
	  <odin:groupBox title="查询条件" >
	  <table align="center">  
	   <odin:tabLayOut/> 
         	<tr>
				<odin:select property="eab035" label="所属行政区" codeType="EAB036" filter="aaa102 in ('11','2','12')"  onchange="eab035Change"/>
			    <odin:select property="eab036" label="所属镇/街道" codeType="EAB036"  required="true"/>   	
			</tr>
	   </table>
	   </odin:groupBox>
	</td>
</tr>
<tr>
  <td>
	  <odin:groupBox title="定位" >
	  <table align="center">  
	   <odin:tabLayOut/> 
	   <tr>
         	<odin:textEdit property="ejc001" label="失业证号"   size="20"  colspan="2" />
         	<odin:textEdit property="aae135" label="身份证号码"     size="20"  colspan="2" />
         	<odin:textEdit property="aac003" label="姓名"    size="20"   colspan="2" />
         	  <td  ><odin:button  handler="find" text="定位"  property="s1"/></td>
        </tr> 
	   </table>
	   </odin:groupBox>
	</td>
</tr>

<tr>
<td colspan="6">
<odin:gridSelectColJs name="ejc004" codeType="EJC004"></odin:gridSelectColJs>
<odin:gridSelectColJs name="ejc016" codeType="EJC016"></odin:gridSelectColJs>
<odin:editgrid property="gridItem"  title="待遇信息" width="770" autoFill="false" height="430"   sm="row">
<odin:gridDataModel>
  <odin:gridDataCol name="flag" />
  <odin:gridDataCol name="aac001" />
  <odin:gridDataCol name="ejc004" />
  <odin:gridDataCol name="ejc001" />
  <odin:gridDataCol name="eac001" />
  <odin:gridDataCol name="aae135" />
  <odin:gridDataCol name="aac003" />
  <odin:gridDataCol name="ajc097" />
  <odin:gridDataCol name="eae007" />
  <odin:gridDataCol name="eae008" />  
  <odin:gridDataCol name="ajc151" />  
  <odin:gridDataCol name="ajc076" />
  <odin:gridDataCol name="salary" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn width="30"/>
  <odin:gridColumn  header="selectall" gridName="gridItem"  dataIndex="flag" width="30" edited="true" editor="checkbox" />
  <odin:gridColumn  header="" dataIndex="aac001" hidden="true"/>
  <odin:gridColumn  header="失业类型" dataIndex="ejc004" codeType="EJC004" edited="false" editor="select" width="70"/>
  <odin:gridColumn  header="失业证号" dataIndex="ejc001" width="80"/>
  <odin:gridColumn  header="身份证号码" dataIndex="aae135" edited="false" width="150" />
  <odin:gridColumn  header="社保编码" dataIndex="eac001" edited="false" width="80" hidden="true"/>
  <odin:gridColumn  header="姓名" dataIndex="aac003" width="60"/>
  <odin:gridColumn  header="应发月数" dataIndex="ajc097" hidden="true" width="30"/>
  <odin:gridColumn  header="开始年月" dataIndex="eae007" width="60"/>
  <odin:gridColumn  header="结束年月" dataIndex="eae008" width="60"/>
  <odin:gridColumn  header="失业金" dataIndex="ajc151" width="60"/>
  <odin:gridColumn  header="医疗补贴" dataIndex="ajc076" hidden="true" width="50"/>
  <odin:gridColumn  header="应发金额" dataIndex="salary" width="60" isLast="true"/>
</odin:gridColumnModel> 
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>   
</td>
</tr>
</table>
<script>
	Ext.onReady(				
					function(){	
						var aae011='<%=SysUtil.getCacheCurrentUser().getUser().getUsername()%>';				
						searchStreet(aae011,searchSuccess,doFail);			
					}			       
	);
	 function searchSuccess(response){	
			         	  var aa=response.data;	         	  
			         	  if(aa!=null && aa!=''){//不为空的为街道用户	
								filter="aaa102='"+aa+"'";
							    odin.loadDataForSelectStore('eab036','EAB036',null,filter);
								odin.setSelectValue("eab036","");		
													
								//控制行政区
									odin.setComboReadOnly("eab035",true);
									odin.ext.getCmp("eab035").setEditable(false);
									
			       			 }		          
					}
</script>

</odin:base>
</body>
</html>


