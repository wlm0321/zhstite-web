<%@ page language="java" contentType="text/html; charset=gb2312"
    pageEncoding="gb2312"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<title>Topic list</title>
<odin:head />
<style type="text/css">
<!--
-->
</style>
<script type="text/javascript">
var createXMLTree = function(el, url, callback) {
	var tree = new Ext.tree.TreePanel({
		el:el,
		autoScroll:true,
		enableDD:false,
		containerScroll: true,
		animate:true,
		rootVisible :false,
		header :true,
		frame: true
	});
	var p = new Ext.data.HttpProxy({url:url});
	p.on("loadexception", function(t, o, response, e) {
		if (e) throw e;
		alert('xml数据读取错误！');
	});
	p.load(null,{read:function(response){
				debugger;
				var doc = response.responseXML;
				var root = nodeFromXML(doc.documentElement || doc);
				tree.setRootNode(root);
				Ext.tree.Loaded = true;
				}
			},
			callback || tree.render, tree);
	return tree;
}

var nodeFromXML = function(el) {
	//debugger;
	if (el.tagName != 'node') return;
	var n_text = 'undefined';
	var n_href = '#';
	var n_children = null;
	var isLeaf = 'true';
	Ext.each(el.childNodes, function(elt) {
		if (elt.nodeType != 1) return;
		if (!elt.firstChild) return;
		switch (elt.nodeName) {
			case 'text':
				n_text = elt.firstChild.nodeValue;
				break;
			case 'href':
				n_href = 'javascript:loadpage(\''+elt.firstChild.nodeValue+'\')';
				break;
			case 'children':
				n_children = elt.childNodes;
				isLeaf = 'false';
				break;
		}
	});
	
	//debugger;
	var node = new Ext.tree.TreeNode({
		href : n_href,
		//hrefTarget : 'contentFrame',
		leaf : isLeaf,
		text : n_text
	});
	//debugger;
	if (n_children!=null){
		Ext.each(n_children, function(elem){
		if (elem.nodeType != 1) return;
			n = nodeFromXML(elem);
			node.appendChild(n);
		});	  
	}
	//alert('node added');
	return node;
}
	
Ext.onReady(function(){	
	var tree = createXMLTree('topictree','topics.xml');
	var content = new Ext.Panel({
			border: false,
			layout:'anchor',
			region:'center',
			items: [{
				xtype:'box',
				el:'content',
				border:true
			}]
	});
	var leftnav= new Ext.Panel({
		            region:'west',
                    id:'west-panel',
                    title:'目录',
                    width: 250,
                    minSize: 250,
                    maxSize: 250,
                    collapsible: true,
                    margins:'0 1 0 1',
                    layout:'anchor',
                    items: [{
						xtype:'box',
						el:'topics',
						border:false
					}]
     });
     var viewport = new Ext.Viewport({
          layout:'border',
          items:[leftnav,content]
     });
});

function loadpage(url){
  document.all.contentFrame.src=url;
}

</script>
</head>
<body>
<div id="topics">
 <table border="0" cellpadding="0" width="100%" height="100%" cellspacing="0" style="clear:both">
 	<tr>
 	<td id="topictree">
 	</td>
 	</tr>
 </table></div>
 <div id="content"><iframe frameborder="0" id="contentFrame" width="100%" height="100%"/></div>
</body>
</html>

