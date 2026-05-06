//ODA Generated JavaScript Stub for LikeEnterAccountVS.java.getOldAgeAccountDetail
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getOldAgeAccountDetailStub.js"></script>
function getOldAgeAccountDetail(aaz159,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz159 = aaz159;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/accoutmgmt/likeenteraccount/GetOldAgeAccountDetailAction.do?method=getOldAgeAccountDetail',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

