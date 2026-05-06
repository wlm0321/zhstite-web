//ODA Generated JavaScript Stub for LikeEnterAccountVS.java.getAae140
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAae140Stub.js"></script>
function getAae140(aae140s,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae140s = aae140s;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/accoutmgmt/likeenteraccount/GetAae140Action.do?method=getAae140',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

