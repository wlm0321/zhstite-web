<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%
	String ctxpath = request.getContextPath();
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>供属待遇核定</title>
<odin:head/>
</head>
<body>
<odin:base>
<script>
		      function doSave()
			  {
			      alert('按钮单击事件触发！');     
			  }
</script>

<table width="98%" align="center">
<tr>
	<td>

		<odin:groupBox title="死亡人员基本信息">
			<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<odin:tabLayOut />
			   <tr>
			     <odin:textIconEdit property="AAC001" label="社保编码" ></odin:textIconEdit>
				 <odin:textEdit property="AAB001" label="单位编号" disabled="true" />
				 <odin:textEdit property="AAB004" size="41" disabled="true" />
			   </tr>
			   <tr> 
				 <odin:textEdit property="iscode" label="身份证" disabled="true"/>
			     <odin:textEdit property="psname" label="姓名" disabled="true"/>
			     <odin:select property="sex" editor="true" data="['1', '男'],['2', '女']" label="性别" disabled="true"></odin:select>
			   </tr>
			   <tr>
			     <odin:dateEdit property="birthday" label="出生日期" disabled="true"/> 
			     <odin:dateEdit property="startdate" label="工作日期" disabled="true"/>
			     <odin:select property="AAC009" editor="frue" data="['1', '本市非农户口'],['2', '本市农业户口'],['3', '本省非农户口'],['4', '本省农业户口'],['5', '外省非农户口'],['6', '外省农业户口']" label="户口性质" disabled="true"></odin:select>
			   </tr>
			</table>
		</odin:groupBox> 
        <div id="div_grid"></div>
		<odin:groupBox title="供养人员情况"> 
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<odin:tabLayOut />
			   <tr>
			     <odin:textIconEdit property="es1c012" label="社保编码" ></odin:textIconEdit>
				 <odin:textEdit property="iscode1" label="供养人身份证" disabled="true"/>
			     <odin:textEdit property="psname1" label="供养人姓名" disabled="true"/>
			   </tr>
			   <tr>
	  	         <odin:select property="sex1" editor="false" data="['1', '男'],['2', '女']" label="性别" disabled="true"></odin:select>
			     <odin:select property="AAC0092" editor="false" data="['1', '杭州']" label="长期生活地" required="true"></odin:select>
			     <odin:select property="AAE1462" editor="false" data="['1', '1-社区管理'],['2', '2-社保机构管理'],['3', '3-依托企业管理']" label="社会化管理方式" required="true"></odin:select>
			   </tr>
			   <tr>
			     <odin:select property="AAE145" editor="true" data="['0', '社保直接发放'],['1', '单位代发'],['2', '社会化发放（银行）'],['3', '邮政'],['4', '代理']" label="支付方式" required="true"></odin:select>
			     <odin:select property="AAE0082" editor="true" data="['1', '中国银行'],['1', '工商银行']" label="代发机构" required="true"></odin:select>
			     <odin:textEdit property="AAE101" label="银行帐号"/>
			   </tr>
			   <tr>
			     <odin:textEdit property="EAC003" label="供养费" required="true"/> 
			     <odin:textEdit property="AIC160" label="供养开始年月" required="true"/>
			     <odin:textEdit property="AIC301" label="供养结束年月" required="true"/>
			   </tr>
			   <tr>
			     <odin:select property="AIC332" editor="true" data="['01', '正常退休(农民)'],['02', '精简'],['03', '孤寡老人']" label="供养类型"></odin:select>
			     <odin:select property="AIC312" editor="true" data="['01', '子女'],['02', '夫妻'],['03', '父母'],['04', '其他']" label="供养关系"></odin:select>
			     <odin:textEdit property="AAE0073" label="邮政编码" />
			   </tr>
			   <tr>
			     <odin:textEdit property="AAE0041" label="联系人姓名" /> 
			     <odin:textEdit property="AAE0052" label="固定电话" />
			     <odin:textEdit property="AAE0452" label="移动电话" />
			   </tr>
			   <tr>
			   <odin:textEdit property="ffdz" label="发放地址" colspan="6" size="125"/>
			   </tr>
			   <tr>
			     <odin:textEdit property="AAE006" label="联系地址" colspan="6" size="125" /> 
			   </tr>
			</table>
		</odin:groupBox> 
		
	</td>
	
</tr>
</table>
        <odin:grid property="grid4" applyTo="div_grid" title="供属人员信息" width="750" height="145" >
        <odin:gridDataModel>
          <odin:gridDataCol name="A111"/>
          <odin:gridDataCol name="A222"/>
          <odin:gridDataCol name="A333"/>
          <odin:gridDataCol name="A444"/>
          <odin:gridDataCol name="A555"/>
          <odin:gridDataCol name="A666"/>
          <odin:gridDataCol name="A777"/>
          <odin:gridDataCol name="A888" type="float"/>
          <odin:gridDataCol name="A999"/>
          <odin:gridDataCol name="A000" isLast="true"/>
        </odin:gridDataModel>
        <odin:gridColumnModel>
          <odin:gridColumn id="kok" header="社保编码" width="70" dataIndex="A111"/>
          <odin:gridColumn  header="身份证号码" width="100" dataIndex="A222"/>
          <odin:gridColumn  header="姓名" width="70" dataIndex="A333"/>
          <odin:gridColumn  header="长期生活地" width="70" dataIndex="A444"/>
          <odin:gridColumn  header="社会化管理方式" width="80" dataIndex="A555"/>
          <odin:gridColumn  header="支付方式" width="70" dataIndex="A666"/>
          <odin:gridColumn  header="代发机构" width="70" dataIndex="A777"/>
          <odin:gridColumn  header="供养费" width="70" dataIndex="A888"/>
          <odin:gridColumn  header="供养开始年月" width="70" dataIndex="A999"/>
          <odin:gridColumn  header="供养结束年月" width="70" dataIndex="A000" isLast="true"/>
        </odin:gridColumnModel>
        <odin:griddata>
            ['001','3624264554512145','张三','宁波','直接发放','代发','邮政',10000,'2007-1-1','2007-12-28']
        </odin:griddata>
        </odin:grid>  
<table border="0" id="myform3" align="center" width="750"  cellpadding="0" cellspacing="0">
   <tr>
    <td width="460"></td>
    <td width="60" ><odin:button text="操作日志" handler ="doSave" /></td>
    <td width="60" align="center"><odin:button text="&nbsp保存&nbsp" handler ="doSave" /></td>
    <td width="60" align="center"><odin:button text="&nbsp关闭&nbsp" handler ="doSave" /></td>
   </tr>
</table>  

</odin:base>
</body>
</html>

